package com.nichepilot.nichepilot_backend.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;
import com.nichepilot.nichepilot_backend.dto.VideoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.JsonNode;
import java.util.StringJoiner;


@Service
public class YouTubeService {

    @Value("${youtube.api.key}")
    private String apiKey;
    private final RestClient restClient = RestClient.create();
    private final ObjectMapper objectMapper = new ObjectMapper();
    public String searchVideos(String keyword) {
        return restClient.get()
                .uri("https://www.googleapis.com/youtube/v3/search"
                        + "?part=snippet"
                        + "&q={keyword}"
                        + "&type=video"
                        + "&maxResults=5"
                        + "&key={key}", keyword, apiKey)
                .retrieve()
                .body(String.class);
    }
    public List<VideoResponse>  parseVideos(String keyword) {

        String json = searchVideos(keyword);

        JsonNode root = objectMapper.readTree(json);

        JsonNode items = root.path("items");
        List<VideoResponse> videos = new ArrayList<>();
        StringJoiner videoIds = new StringJoiner(",");

        for (JsonNode video : items) {

            String videoId = video.path("id")
                                  .path("videoId").asString();
            videoIds.add(videoId);
            String title = video.path("snippet")
                                .path("title").asString();

            String channelName = video.path("snippet")
                                      .path("channelTitle").asString();

            VideoResponse response = new VideoResponse(videoId, title, channelName);

            videos.add(response);
        }
        String ids = videoIds.toString();

        String statisticsJson = fetchVideoStatistics(ids);

        System.out.println(statisticsJson);

        return videos;
    }
    
    public String fetchVideoStatistics(String videoIds) {
        return restClient.get()
                .uri("https://www.googleapis.com/youtube/v3/videos"
                        + "?part=statistics"
                        + "&id={videoIds}"
                        + "&key={key}", videoIds, apiKey)
                .retrieve()
                .body(String.class);
    }

}