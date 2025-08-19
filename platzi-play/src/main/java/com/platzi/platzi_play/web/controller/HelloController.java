package com.platzi.platzi_play.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.platzi.platzi_play.domain.service.PlatziPlayAiService;

@RestController
public class HelloController {

    private final PlatziPlayAiService aiService;

    public HelloController(PlatziPlayAiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/hello")
    public String getGreeting() {
        return aiService.generateGreeting();
    }

}
