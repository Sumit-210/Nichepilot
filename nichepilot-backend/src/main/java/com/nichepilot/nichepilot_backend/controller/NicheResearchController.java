package com.nichepilot.nichepilot_backend.controller;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.nichepilot.nichepilot_backend.dto.NicheSearchRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.nichepilot.nichepilot_backend.dto.NicheResponse;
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
 public List<NicheResponse> searchNiches(@RequestBody NicheSearchRequest request){
	 return nicheResearchService.searchNiches(request.getCategory());
 }
}  


