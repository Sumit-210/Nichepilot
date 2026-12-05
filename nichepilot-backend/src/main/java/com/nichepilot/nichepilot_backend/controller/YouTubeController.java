package com.nichepilot.nichepilot_backend.controller;

import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.nichepilot.nichepilot_backend.dto.VideoResponse;
import com.nichepilot.nichepilot_backend.service.YouTubeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class YouTubeController {

    private final YouTubeService youTubeService;

    public YouTubeController(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
    }
    @GetMapping("/api/youtube/search")
    public List<VideoResponse> search(@RequestParam String keyword) {
        return youTubeService.parseVideos(keyword);
    }
}