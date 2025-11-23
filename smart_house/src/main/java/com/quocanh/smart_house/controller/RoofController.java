package com.quocanh.smart_house.controller;


import com.quocanh.smart_house.model.Roof;
import com.quocanh.smart_house.service.RoofService;
import com.quocanh.smart_house.repository.RoofRepository;
import com.quocanh.smart_house.service.RoofService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roof")
public class RoofController {

    @Autowired
    private RoofService roofService;

    @GetMapping("/status")
    public Roof getStatus() {
        return roofService.getRoof();
    }
    @PostMapping("/open")
    public Roof openRoof() {
        return roofService.openRoof();
    }

    @PostMapping("/close")
    public Roof closeRoof() {
        return roofService.closeRoof();
    }

    // Cập nhật cảm biến mưa từ IoT
    @PostMapping("/rain")
    public Roof updateRain(@RequestParam boolean raining) {
        return roofService.updateRain(raining);
    }

}
