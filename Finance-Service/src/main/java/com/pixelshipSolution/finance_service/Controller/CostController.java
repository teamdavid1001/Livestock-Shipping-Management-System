package com.pixelshipSolution.finance_service.Controller;


import com.pixelshipSolution.finance_service.Services.CostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/finance")
public class CostController {

    @Autowired
    private CostService service; // Inject Service, NOT Repository

    @GetMapping("/calculate")
    public Double calculateCost(
            @RequestParam String type,
            @RequestParam int quantity,
            @RequestParam double distance) {

        // Delegate work to the Service Layer
        return service.calculateAndSave(type, quantity, distance);
    }
}