package com.nichepilot.nichepilot_backend.controller;

import org.springframework.web.bind.annotation.RestController;
import com.nichepilot.nichepilot_backend.service.YouTubeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tools.jackson.databind.JsonNode;

@RestController
public class YouTubeController {

    private final YouTubeService youTubeService;

    public YouTubeController(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
    }
    @GetMapping("/api/youtube/search")
    public JsonNode search(@RequestParam String keyword) {
        return youTubeService.parseVideos(keyword);
    }
}