package com.quocanh.smart_house.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.quocanh.smart_house.model.LightUsage;

@Repository
public interface LightUsageRepository extends JpaRepository<LightUsage,Long> {

}
