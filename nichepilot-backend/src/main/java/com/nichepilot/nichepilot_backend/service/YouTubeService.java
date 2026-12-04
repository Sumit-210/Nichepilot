package com.nichepilot.nichepilot_backend.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.JsonNode;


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
    public JsonNode parseVideos(String keyword) {

        String json = searchVideos(keyword);

        JsonNode root = objectMapper.readTree(json);

        JsonNode items = root.path("items");

        for (JsonNode video : items) {

            String videoId = video.path("id")
                                  .path("videoId").asString();

            String title = video.path("snippet")
                                .path("title").asString();

            String channelName = video.path("snippet")
                                      .path("channelTitle").asString();

            System.out.println(videoId);
            System.out.println(title);
            System.out.println(channelName);
        }
		return items;
    }

}