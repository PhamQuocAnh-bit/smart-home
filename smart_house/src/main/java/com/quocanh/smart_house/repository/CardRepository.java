package com.quocanh.smart_house.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quocanh.smart_house.model.Card;

import java.util.Optional;

public interface CardRepository extends JpaRepository<Card,Long> {
    Optional<Card> findByUId(String uId) ;
}
