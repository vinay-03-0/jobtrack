package com.vinay.jobtrack;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JobApplicationControllerTest {

    @Mock
    private JobApplicationRepository repository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private Principal principal;

    @Mock
    private BindingResult bindingResult;

    @InjectMocks
    private JobApplicationController controller;

    private User loggedInUser() {
        User user = new User();
        user.setUsername("vinay");
        when(principal.getName()).thenReturn("vinay");
        when(userRepository.findByUsername("vinay")).thenReturn(Optional.of(user));
        return user;
    }

    @Test
    void listShowsOnlyTheLoggedInUsersApplications() {
        User user = loggedInUser();
        JobApplication app = new JobApplication();
        when(repository.findByUser(user)).thenReturn(List.of(app));
        Model model = new ExtendedModelMap();

        String view = controller.list(model, principal);

        assertEquals("applications", view);
        assertEquals(List.of(app), model.getAttribute("applications"));
        assertEquals("vinay", model.getAttribute("username"));
    }

    @Test
    void addSavesApplicationWithTheLoggedInUserAsOwner() {
        User user = loggedInUser();
        when(bindingResult.hasErrors()).thenReturn(false);
        JobApplication app = new JobApplication();

        String view = controller.add(app, bindingResult, new ExtendedModelMap(), principal);

        assertEquals("redirect:/", view);
        assertSame(user, app.getUser());
        verify(repository).save(app);
    }

    @Test
    void addWithValidationErrorsDoesNotSave() {
        loggedInUser();
        when(bindingResult.hasErrors()).thenReturn(true);

        String view = controller.add(new JobApplication(), bindingResult,
                new ExtendedModelMap(), principal);

        assertEquals("applications", view);
        verify(repository, never()).save(any());
    }

    @Test
    void deleteRemovesTheUsersOwnApplication() {
        User user = loggedInUser();
        JobApplication app = new JobApplication();
        when(repository.findByIdAndUser(5L, user)).thenReturn(Optional.of(app));

        String view = controller.delete(5L, principal);

        assertEquals("redirect:/", view);
        verify(repository).delete(app);
    }

    @Test
    void deleteIgnoresAnApplicationOwnedBySomeoneElse() {
        User user = loggedInUser();
        when(repository.findByIdAndUser(9L, user)).thenReturn(Optional.empty());

        controller.delete(9L, principal);

        verify(repository, never()).delete(any());
    }
}