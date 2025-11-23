package com.quocanh.smart_house.repository;
import com.quocanh.smart_house.model.Roof;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoofRepository extends JpaRepository<Roof,Long> {
}
