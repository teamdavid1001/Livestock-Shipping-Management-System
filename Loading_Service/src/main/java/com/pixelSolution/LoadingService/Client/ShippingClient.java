package com.pixelSolution.LoadingService.Client;


import com.pixelSolution.LoadingService.DTO.ShipResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// ERROR TRAP: The 'name' must match application.properties of Shipping Service EXACTLY.
@FeignClient(name = "shipping-service")
public interface ShippingClient {

    // This calls the GET method you created in Shipping Service earlier
    @GetMapping("/api/ships/{id}")
    ShipResponse getShipById(@PathVariable("id") Long id);
}