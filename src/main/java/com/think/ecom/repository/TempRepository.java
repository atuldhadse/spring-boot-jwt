package com.think.ecom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.think.ecom.entity.Temp;

@Repository
public interface TempRepository extends JpaRepository<Temp, Long> {

}
