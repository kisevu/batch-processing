package com.ameda.com.Batch_Processing.repository;

import com.ameda.com.Batch_Processing.entity.WholeSaleTradeSurveyMatch2025;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WholeSurveyTradeSurveyDao extends JpaRepository<WholeSaleTradeSurveyMatch2025, Integer> {
}
