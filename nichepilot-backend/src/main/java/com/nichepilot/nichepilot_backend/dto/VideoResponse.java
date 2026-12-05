package com.nichepilot.nichepilot_backend.dto;

public class VideoResponse {

    private String videoId;
    private String title;
    private String channelName;
	public VideoResponse(String videoId, String title, String channelName) {
		super();
		this.videoId = videoId;
		this.title = title;
		this.channelName = channelName;
	}
	public String getVideoId() {
		return videoId;
	}
	public String getTitle() {
		return title;
	}
	public String getChannelName() {
		return channelName;
	}
	

}