package com.vinay.jobtrack;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class JobApplicationController {

    private final JobApplicationRepository repository;

    public JobApplicationController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("applications", repository.findAll());
        model.addAttribute("application", new JobApplication());
        return "applications";
    }

    @PostMapping("/applications")
    public String add(@ModelAttribute JobApplication application) {
        repository.save(application);
        return "redirect:/";
    }

    @GetMapping("/applications/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        JobApplication application = repository.findById(id).orElseThrow();
        model.addAttribute("application", application);
        return "edit";
    }

    @PostMapping("/applications/update")
    public String update(@ModelAttribute JobApplication application) {
        repository.save(application);
        return "redirect:/";
    }

    @PostMapping("/applications/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}