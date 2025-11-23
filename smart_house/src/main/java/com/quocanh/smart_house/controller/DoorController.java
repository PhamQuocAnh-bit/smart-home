package com.quocanh.smart_house.controller;


import com.quocanh.smart_house.model.DoorState;
import com.quocanh.smart_house.repository.DoorStateRepository;
import com.quocanh.smart_house.service.SercurityService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/door")
@CrossOrigin(origins = "*")
public class DoorController {
    private final SercurityService sercurityService;
    private final DoorStateRepository doorStateRepository;

    public DoorController(SercurityService sercurityService, DoorStateRepository doorStateRepository) {
        this.sercurityService = sercurityService;
        this.doorStateRepository = doorStateRepository;
    }

    // Lấy trạng thái cửa
    @GetMapping("/status")
    public DoorState getDoorStatus() {
        return doorStateRepository.findById(1L).orElse(new DoorState());
    }

    // Bấm nút "Mở cửa"
    @PostMapping("/open")
    public Map<String, Object> openDoor() {
        DoorState door = doorStateRepository.findById(1L).orElse(new DoorState());
        door.setMode(DoorState.Mode.Unlock);  // Mở cửa ngay lập tức
        doorStateRepository.save(door);
        return Map.of("status", "opened");
    }

    // Bấm nút "Khóa cửa" (chỉ mở nếu quẹt thẻ hợp lệ)
    @PostMapping("/secure-open")
    public Map<String, Object> secureOpen(@RequestBody Map<String,String> body) {
        String uid = body.get("uid");
        boolean valid = sercurityService.checkCard(uid);

        DoorState door = doorStateRepository.findById(1L).orElse(new DoorState());

        if(valid) {
            door.setMode(DoorState.Mode.Unlock);
        } else {
            door.setMode(DoorState.Mode.Lock);
            door.setFailCount(door.getFailCount() + 1);
        }

        doorStateRepository.save(door);
        return Map.of("status", door.getMode(), "validCard", valid, "failCount", door.getFailCount());
    }

    // Bấm nút "Khóa cửa"
    @PostMapping("/lock")
    public Map<String,Object> lockDoor() {
        DoorState door = doorStateRepository.findById(1L).orElse(new DoorState());
        door.setMode(DoorState.Mode.Lock);
        doorStateRepository.save(door);
        return Map.of("status","locked");
    }
}
