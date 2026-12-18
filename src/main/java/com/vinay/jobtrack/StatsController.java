package com.vinay.jobtrack;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class StatsController {

    private static final List<String> STATUSES =
            List.of("WISHLIST", "APPLIED", "INTERVIEW", "OFFER", "REJECTED");

    private final JobApplicationRepository repository;
    private final UserRepository userRepository;

    public StatsController(JobApplicationRepository repository,
                           UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    @GetMapping("/stats")
    public String stats(Model model, Principal principal) {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();

        Map<String, Long> counts = new LinkedHashMap<>();
        long total = 0;
        for (String status : STATUSES) {
            long count = repository.countByUserAndStatus(user, status);
            counts.put(status, count);
            total += count;
        }

        model.addAttribute("counts", counts);
        model.addAttribute("total", total);
        model.addAttribute("username", user.getUsername());
        return "stats";
    }
}