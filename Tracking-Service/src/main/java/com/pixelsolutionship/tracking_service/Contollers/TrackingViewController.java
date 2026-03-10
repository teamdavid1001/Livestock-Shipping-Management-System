package com.pixelsolutionship.tracking_service.Contollers;


import com.pixelsolutionship.tracking_service.Enities.Tracking;
import com.pixelsolutionship.tracking_service.Repositories.TrackingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class TrackingViewController {

    @Autowired
    private TrackingRepository repository;

    @GetMapping("/dashboard")
    public String showDashboard(@RequestParam(required = false) Long shipId, Model model) {
        if (shipId != null) {
            List<Tracking> history = repository.findByShipId(shipId);
            model.addAttribute("history", history);
            model.addAttribute("searchedId", shipId);
        }
        return "dashboard"; // Looks for dashboard.html
    }
}