package com.pixelSolution.LoadingService.Contollers;

import com.pixelSolution.LoadingService.DTO.ShipmentFormWrapper; // Ensure this DTO exists
import com.pixelSolution.LoadingService.Entities.Shipment;
import com.pixelSolution.LoadingService.Entities.ShipmentItem;
import com.pixelSolution.LoadingService.Enums.LivestockType;
import com.pixelSolution.LoadingService.Services.LoadingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class BookingFlowController {

    @Autowired
    private LoadingService service;

    // STEP 1: Show the Visual Selection Page
    @GetMapping("/book/step1")
    public String showSelectionPage(Model model) {
        Map<String, List<LivestockType>> animalsByCategory = Arrays.stream(LivestockType.values())
                .collect(Collectors.groupingBy(type -> type.getCategory().getDisplayName()));

        model.addAttribute("animalMap", animalsByCategory);
        return "select-livestock";
    }

    // STEP 2: Show the Form for Multiple Animals
    @GetMapping("/book/step2-multi")
    public String showMultiDetails(@RequestParam("selectedTypes") List<LivestockType> types, Model model) {

        ShipmentFormWrapper form = new ShipmentFormWrapper();
        List<ShipmentItem> items = new ArrayList<>();

        for (LivestockType type : types) {
            ShipmentItem item = new ShipmentItem();
            item.setType(type);
            items.add(item);
        }
        form.setItems(items);

        model.addAttribute("shipmentWrapper", form);
        return "booking-multi-details";
    }

    // STEP 3: Save Everything
    @PostMapping("/book/process-multi")
    public String processMultiBooking(@ModelAttribute ShipmentFormWrapper form) {

        Shipment shipment = new Shipment();
        shipment.setTripDistance(form.getTripDistance());

        // We only transfer items where quantity > 0
        for (ShipmentItem item : form.getItems()) {
            if (item.getQuantity() > 0) {
                shipment.addItem(item);
            }
        }

        // Logic moved to Service to keep Controller clean
        service.saveShipment(shipment);

        return "redirect:/Loading-dashboard";
    }
}