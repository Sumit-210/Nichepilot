package com.nichepilot.nichepilot_backend.service;
import org.springframework.stereotype.Service;
@Service
public class NicheResearchService {
public String searchNiches(String category) {
	return "Recived Category: "+ category;
}
}
