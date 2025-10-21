package com.ameda.com.Batch_Processing.repository;

import com.ameda.com.Batch_Processing.entity.LiteracyRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LiteracyRecordRepo extends JpaRepository<LiteracyRecord,String> {
}
