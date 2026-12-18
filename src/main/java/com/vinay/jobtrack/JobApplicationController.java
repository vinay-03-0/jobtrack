package com.vinay.jobtrack;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
public class JobApplicationController {

    private final JobApplicationRepository repository;
    private final UserRepository userRepository;

    public JobApplicationController(JobApplicationRepository repository,
                                    UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    private User currentUser(Principal principal) {
        return userRepository.findByUsername(principal.getName()).orElseThrow();
    }

    @GetMapping("/")
    public String list(Model model, Principal principal) {
        User user = currentUser(principal);
        model.addAttribute("applications", repository.findByUser(user));
        model.addAttribute("application", new JobApplication());
        model.addAttribute("username", user.getUsername());
        return "applications";
    }

    @PostMapping("/applications")
    public String add(@Valid @ModelAttribute("application") JobApplication application,
                      BindingResult result,
                      Model model,
                      Principal principal) {
        User user = currentUser(principal);
        if (result.hasErrors()) {
            model.addAttribute("applications", repository.findByUser(user));
            model.addAttribute("username", user.getUsername());
            return "applications";
        }
        application.setId(null);
        application.setUser(user);
        repository.save(application);
        return "redirect:/";
    }

    @GetMapping("/applications/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, Principal principal) {
        JobApplication application = repository
                .findByIdAndUser(id, currentUser(principal))
                .orElseThrow();
        model.addAttribute("application", application);
        return "edit";
    }

    @PostMapping("/applications/update")
    public String update(@Valid @ModelAttribute("application") JobApplication form,
                         BindingResult result,
                         Principal principal) {
        if (result.hasErrors()) {
            return "edit";
        }
        JobApplication existing = repository
                .findByIdAndUser(form.getId(), currentUser(principal))
                .orElseThrow();
        existing.setCompany(form.getCompany());
        existing.setRole(form.getRole());
        existing.setStatus(form.getStatus());
        existing.setLink(form.getLink());
        existing.setAppliedDate(form.getAppliedDate());
        existing.setNotes(form.getNotes());
        repository.save(existing);
        return "redirect:/";
    }

    @PostMapping("/applications/{id}/delete")
    public String delete(@PathVariable Long id, Principal principal) {
        repository.findByIdAndUser(id, currentUser(principal))
                .ifPresent(repository::delete);
        return "redirect:/";
    }
}