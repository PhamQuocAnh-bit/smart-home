package com.quocanh.smart_house.service;


import com.quocanh.smart_house.repository.RoofRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import com.quocanh.smart_house.model.Roof;

@Service
public class RoofService {
    @Autowired
    private RoofRepository roofRepository;

    // lay mai che
    public Roof getRoof(){
        Optional<Roof> opt = roofRepository.findAll().stream().findFirst();
        if (opt.isPresent()) return opt.get();
        // Nếu chưa có, tạo mặc định đóng và không mưa
        Roof roof = new Roof(false, false);
        roofRepository.save(roof);
        return roof;
    }
    public Roof openRoof() {
        Roof roof = getRoof();
        if (!roof.isRain()) {
            roof.setOpen(true);
            roofRepository.save(roof);
        }
        return roof;
    }

    public Roof closeRoof() {
        Roof roof = getRoof();
        roof.setOpen(false);
        roofRepository.save(roof);
        return roof;
    }

    public Roof updateRain(boolean raining) {
        Roof roof = getRoof();
        roof.setRain(raining);
        // Nếu đang mưa và mái che mở → tự đóng
        if (raining && roof.isOpen()) {
            roof.setOpen(false);
        }
        roofRepository.save(roof);
        return roof;
    }
}
