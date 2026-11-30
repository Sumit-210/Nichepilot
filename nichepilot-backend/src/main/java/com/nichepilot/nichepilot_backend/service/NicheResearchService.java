package com.nichepilot.nichepilot_backend.service;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.nichepilot.nichepilot_backend.dto.NicheResponse;
@Service
public class NicheResearchService {
	public List<NicheResponse> searchNiches(String category) {

	    List<NicheResponse> niches = new ArrayList<>();

	    niches.add(new NicheResponse(
	        "Gaming Tutorials",
	        "Tutorials, tips and beginner guides"
	    ));

	    niches.add(new NicheResponse(
	        "Gaming News",
	        "Updates, esports and gaming announcements"
	    ));

	    return niches;
	}
}
