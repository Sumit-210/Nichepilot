package com.nichepilot.nichepilot_backend.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.nichepilot.nichepilot_backend.dto.NicheSearchRequest;

@RestController
public class NicheResearchController {
 @PostMapping("/api/niches/search")
 public String searchNiches(@RequestBody NicheSearchRequest request) {
	 return "Recvived category : "+request.getCategory();
 }
}  
