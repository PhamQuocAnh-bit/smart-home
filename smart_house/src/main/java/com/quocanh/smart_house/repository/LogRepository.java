package com.quocanh.smart_house.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quocanh.smart_house.model.Log;

import java.time.LocalDateTime;
import java.util.List;

public interface LogRepository extends JpaRepository<Log,Long> {
    List<Log> findByUidAndTimeAfter(String uid, LocalDateTime after);

}
