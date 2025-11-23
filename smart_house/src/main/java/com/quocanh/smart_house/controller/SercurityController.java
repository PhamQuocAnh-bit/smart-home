package com.quocanh.smart_house.controller;


import com.quocanh.smart_house.repository.CardRepository;
import com.quocanh.smart_house.service.SercurityService;
import org.springframework.web.bind.annotation.*;
import com.quocanh.smart_house.service.SercurityService;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins ="*")
public class SercurityController {
    private final SercurityService sercurityService;

    public SercurityController(SercurityService sercurityService) {
        this.sercurityService = sercurityService;
    }
    // Lay danh sach the
    @GetMapping("/cards")
    public Map<String, Object> getAllCards() {
        return Map.of("cards", sercurityService.getAllCards());
    }

    @GetMapping("/security")
    public Map<String,Object> getSercurityMode(){
        return Map.of("security", sercurityService.isSercurityMode());
    }
    @PostMapping("/toggle-security")
    public Map<String,Object> toggleSercurity(){
        sercurityService.toggleSercurityMode();
        return Map.of("security", sercurityService.isSercurityMode());

    }
    // kiem tra the
    @PostMapping("/check-card")
    public Map<String,Object> checkCard(@RequestBody Map<String,String> body ){
        String uid = body.get("uid");
        boolean valid = sercurityService.checkCard(uid);
        return Map.of("valid", valid);
    }
    // them the
    @PostMapping("/add-card")
    public Map<String,Object> addCard(@RequestBody Map<String,String> body ){
        String uid = body.get("uid");
        String owner = body.getOrDefault("owner","Unknown");
        sercurityService.addCard(uid,owner);
        return Map.of("message" , "Them the thanh cong") ;
    }
    // xoa the
    @DeleteMapping("/delete-card/{uid}")
    public Map<String,Object> deleteCard(@PathVariable String uid){
        sercurityService.deleteCard(uid);
        return Map.of("message" , "Xoa thanh cong") ;
    }
    // api lay the tu adurino
    @PostMapping("/new-card")
    public Map<String, Object> newCard(@RequestBody Map<String,String> body){
        String uid = body.get("uid");
        sercurityService.saveTempUid(uid);
        return Map.of("status", "ok");
    }
    // lay the cuoi cung ( neu nguoi dung quet nhieu lan, se id the lan cuoi cung )
    @GetMapping("/latest-card")
    public Map<String, Object> latestCard(){
        String uid = sercurityService.getLastUid();
        if(uid == null) {
            return Map.of("available", false);
        }
        return Map.of("available", true, "uid", uid);
    }





}
