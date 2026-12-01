package com.nichepilot.nichepilot_backend.service;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.nichepilot.nichepilot_backend.dto.NicheResponse;
@Service
public class NicheResearchService {
	public List<NicheResponse> searchNiches(String category) {

	    List<NicheResponse> niches = new ArrayList<>();

	    switch (category) {

	    case "Gaming":
	        niches.add(new NicheResponse(
	            "Gaming Tutorials",
	            "Tutorials and beginner guides"
	        ));
	        break;

	    case "Technology":
	        niches.add(new NicheResponse(
	            "AI Tools",
	            "AI tutorials and productivity tools"
	        ));
	        break;

	    default:
	        break;
	}

	    return niches;
	}
}
