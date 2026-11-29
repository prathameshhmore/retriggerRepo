package com.batch.batch_retrigger.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.batch.batch_retrigger.model.BatchRecordEntity;

public interface BatchRecordRepository extends JpaRepository<BatchRecordEntity, Long>{
	
	Optional<BatchRecordEntity> findByRecordIdAndCorrelationId(String recordId,String correlationId);

    List<BatchRecordEntity> findByCorrelationId(String correlationId);
}
