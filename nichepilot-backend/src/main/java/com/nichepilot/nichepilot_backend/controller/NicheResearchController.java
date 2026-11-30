package com.nichepilot.nichepilot_backend.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.nichepilot.nichepilot_backend.dto.NicheSearchRequest;
import com.nichepilot.nichepilot_backend.service.NicheResearchService;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
public class NicheResearchController {
	private final NicheResearchService nicheResearchService;
	public NicheResearchController(NicheResearchService nicheResearchService) {
		this.nicheResearchService = nicheResearchService;
	}
 @PostMapping("/api/niches/search")
 public String searchNiches(@RequestBody NicheSearchRequest request) {
	 return nicheResearchService.searchNiches(request.getCategory());
 }
}  


