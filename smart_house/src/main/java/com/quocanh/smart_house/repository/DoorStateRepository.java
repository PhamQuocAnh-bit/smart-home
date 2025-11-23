package com.quocanh.smart_house.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quocanh.smart_house.model.DoorState;

public interface DoorStateRepository extends JpaRepository<DoorState, Long> {}
