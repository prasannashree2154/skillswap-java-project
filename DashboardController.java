package com.skillswap.controller;

import com.skillswap.entity.User;
import com.skillswap.repository.UserRepository;
import com.skillswap.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private MatchService matchService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/matches")
    public String matches(Model model) {

        User user = userRepository.findAll().get(0);

        model.addAttribute("users",
                matchService.findMatches(user.getLearnSkill()));

        return "matches";
    }
}