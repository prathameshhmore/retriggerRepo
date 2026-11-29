package com.batch.batch_retrigger.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "batch_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BatchRecordEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "record_id", nullable = false)
    private String recordId;

    @Column(nullable = false)
    private String status;   // SUCCESS | FAILED | SKIPPED

    @Column(name = "retry_count")
    private int retryCount;

    @Column(name = "correlation_id")
    private String correlationId;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
    
}
