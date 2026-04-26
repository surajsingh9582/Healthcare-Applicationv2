package com.healthcare.repository;

import com.healthcare.models.InsuranceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceEntityRepository extends JpaRepository<InsuranceEntity, Integer> {
}