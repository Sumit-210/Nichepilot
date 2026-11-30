package com.nichepilot.nichepilot_backend.dto;

public class NicheResponse {
	private String nicheName;
	private String description;

	public NicheResponse(String nicheName, String description) {
		super();
		this.nicheName = nicheName;
		this.description = description;
	}

	public String getNicheName() {
		return nicheName;
	}
	
	

	public String getDescription() {
		return description;
	}

}
