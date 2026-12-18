package com.vinay.jobtrack;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JobApplicationValidationTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private JobApplication validApplication() {
        JobApplication app = new JobApplication();
        app.setCompany("Infosys");
        app.setRole("Java Intern");
        app.setStatus("APPLIED");
        return app;
    }

    @Test
    void validApplicationHasNoViolations() {
        Set<ConstraintViolation<JobApplication>> violations =
                validator.validate(validApplication());
        assertTrue(violations.isEmpty());
    }

    @Test
    void blankCompanyIsRejected() {
        JobApplication app = validApplication();
        app.setCompany("   ");
        Set<ConstraintViolation<JobApplication>> violations = validator.validate(app);
        assertEquals(1, violations.size());
        assertEquals("Company is required", violations.iterator().next().getMessage());
    }

    @Test
    void missingRoleIsRejected() {
        JobApplication app = validApplication();
        app.setRole(null);
        assertEquals(1, validator.validate(app).size());
    }

    @Test
    void unknownStatusIsRejected() {
        JobApplication app = validApplication();
        app.setStatus("HIRED_ALREADY");
        Set<ConstraintViolation<JobApplication>> violations = validator.validate(app);
        assertEquals(1, violations.size());
        assertEquals("Invalid status", violations.iterator().next().getMessage());
    }

    @Test
    void tooLongCompanyIsRejected() {
        JobApplication app = validApplication();
        app.setCompany("A".repeat(101));
        assertEquals(1, validator.validate(app).size());
    }
}