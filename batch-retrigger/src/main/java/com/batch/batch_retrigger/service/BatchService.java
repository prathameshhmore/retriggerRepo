package com.batch.batch_retrigger.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.batch.batch_retrigger.dto.BatchResult;
import com.batch.batch_retrigger.model.BatchRecord;
import com.batch.batch_retrigger.model.BatchRecordEntity;
import com.batch.batch_retrigger.repo.BatchRecordRepository;
import com.batch.batch_retrigger.util.CorrelationIdUtil;

@Service
public class BatchService {
	
	@Value("${batch.max.retry}")
	private int maxRetry;
	
	@Autowired
	private BatchRecordRepository batchRecordRepository;

	
	private static final Logger log = LoggerFactory.getLogger(BatchService.class);

	public BatchResult process(String inputPath, String successPath, String failurePath, String skippedPath) {

	    String correlationId = CorrelationIdUtil.generate();
	    
	    long startTime = System.currentTimeMillis();
	    int totalRecords = 0;
	    int success = 0;
	    int failure = 0;
	    int skipped = 0;
	    
	    BatchResult result = new BatchResult();
        result.setCorrelationId(correlationId);

	    log.info("[{}] Batch started", correlationId);
	    log.info("[{}] Input file: {}", correlationId, inputPath);

	    try (BufferedReader reader = new BufferedReader(new FileReader(inputPath));
	         BufferedWriter successWriter = new BufferedWriter(new FileWriter(successPath, true));
	         BufferedWriter failureWriter = new BufferedWriter(new FileWriter(failurePath, true));
	         BufferedWriter skippedWriter = new BufferedWriter(new FileWriter(skippedPath, true))) {

	        String line;

	        while ((line = reader.readLine()) != null) {
	        	
	        	totalRecords++;

	            BatchRecord record = parseLine(line);
	            
	            log.info("[{}] Processing record {}", correlationId, record.getRecordId());

	            // Already SUCCESS → skip
	            if ("SUCCESS".equals(record.getStatus())) {
	            	skipped++;
	                skippedWriter.write(record.getRecordId() + "|SKIPPED|" + record.getRetryCount());
	                skippedWriter.newLine();

	                log.info("[{}] Record {} already SUCCESS, skipped", correlationId, record.getRecordId());
	                saveOrUpdateRecord(record, "SKIPPED", correlationId);
	                continue;
	            }

	            // Retry limit exceeded → skip
	            if ("FAILED".equals(record.getStatus()) && record.getRetryCount() >= maxRetry) {
	            	skipped++;
	                skippedWriter.write(record.getRecordId() + "|SKIPPED|" + record.getRetryCount());
	                skippedWriter.newLine();
	                
	                log.warn("[{}] Record {} skipped after max retry {}", correlationId, record.getRecordId(), maxRetry);
	                saveOrUpdateRecord(record, "SKIPPED", correlationId);
	                continue;
	            }

	            boolean processed = processRecord(record);

	            if (processed) {
	            	success++;
	                successWriter.write(record.getRecordId() + "|SUCCESS|" + record.getRetryCount());
	                successWriter.newLine();

	                log.info("[{}] Record {} processed successfully", correlationId, record.getRecordId());
	                
	                saveOrUpdateRecord(record, "SUCCESS", correlationId);
	            } else {
	            	failure++;
	                record.incrementRetry();	// retryCount increased here
	                failureWriter.write(record.getRecordId() + "|FAILED|" + record.getRetryCount());
	                failureWriter.newLine();

	                log.error("[{}] Record {} failed. Retry count={}", correlationId, record.getRecordId(), record.getRetryCount());
	                saveOrUpdateRecord(record, "FAILED", correlationId);
	            }
	        }
	        log.info("[{}] Batch completed successfully #############", correlationId);
	       
	    } catch (Exception e) {
	        log.error("[{}] Batch failed", correlationId, e);
	    }
	    
	    result.setTotalRecords(totalRecords);
        result.setSuccessCount(success);
        result.setFailureCount(failure);
        result.setSkippedCount(skipped);
        result.setExecutionTimeMs(System.currentTimeMillis() - startTime);
        return result;
	}

	
	private BatchRecord parseLine(String line) {
		String[] parts = line.split("\\|");
		
		if (parts.length != 3) {
	        throw new IllegalArgumentException("Invalid line format: " + line);
	    }

	    return new BatchRecord(parts[0].trim(), parts[1].trim(), Integer.parseInt(parts[2].trim()) );
	
    }

    private boolean processRecord(BatchRecord record) {
        // Simulate business logic
    	// If hash is even → SUCCESS
    	// If hash is odd → FAILED
        return record.getRecordId().hashCode() % 2 == 0;
    }
    
    
    private void saveOrUpdateRecord(BatchRecord record,  String finalStatus, String correlationId) {
        BatchRecordEntity entity = batchRecordRepository.findByRecordIdAndCorrelationId(record.getRecordId(),correlationId).orElse(new BatchRecordEntity());                      

        entity.setRecordId(record.getRecordId());
        entity.setStatus(finalStatus);
        entity.setRetryCount(record.getRetryCount());
        entity.setCorrelationId(correlationId);
        entity.setLastUpdated(LocalDateTime.now());

        batchRecordRepository.save(entity);
    }

}
