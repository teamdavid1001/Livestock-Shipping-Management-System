package com.pixelSolution.LoadingService.Client;

// 1. CHECK IMPORTS VERY CAREFULLY
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "finance-service")
public interface FinanceClient {

    @GetMapping("/api/finance/calculate")
    Double getCost(
            @RequestParam("type") String type,      // Must be "type"
            @RequestParam("quantity") int quantity, // Must be "quantity"
            @RequestParam("distance") double distance // Must be "distance"
    );
}