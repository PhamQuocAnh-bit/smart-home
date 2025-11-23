package com.quocanh.smart_house.service;


import com.quocanh.smart_house.repository.CardRepository;
import com.quocanh.smart_house.repository.LogRepository;
import org.springframework.stereotype.Service;
import com.quocanh.smart_house.repository.CardRepository;
import com.quocanh.smart_house.repository.LogRepository;
import com.quocanh.smart_house.model.Card;
import com.quocanh.smart_house.model.Log;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SercurityService {
    private final CardRepository cardRepository;
    private final LogRepository logRepository;
    public boolean sercurityMode = false ;

    private SercurityService(CardRepository cardRepository, LogRepository logRepository) {
        this.cardRepository = cardRepository;
        this.logRepository = logRepository;

    }
    public boolean isSercurityMode() {
        return sercurityMode;
    }
    public void toggleSercurityMode() {
        sercurityMode = !sercurityMode;
    }
    public boolean checkCard(String uid) {
        boolean valid = cardRepository.findByUId(uid)
                .map(Card::isActive) .orElse(false);
       Log log = new Log(uid, true,"Thanh cong");
       logRepository.save(log);
        return valid; }
    // them the

    public void addCard(String uid , String owner) {
        if(cardRepository.findByUId(uid).isPresent()) {
            throw new RuntimeException("The da ton tai ") ;
        }
        cardRepository.save(new Card(null,uid,owner,true));
    }

    // xoa the
    public void deleteCard(String uid) {
        cardRepository.findByUId(uid).ifPresent(cardRepository::delete);
    }
    // lay danh sach thẻ
    public List<Map<String, String>> getAllCards() {
        return cardRepository.findAll()
                .stream()
                .map(card -> Map.of("uid", card.getuId(), "owner", card.getOwner()))
                .collect(Collectors.toList());
    }
    private String lastUid = null;

    public void saveTempUid(String uid) {
        this.lastUid = uid;
    }

    public String getLastUid() {
        return lastUid;
    }



}
