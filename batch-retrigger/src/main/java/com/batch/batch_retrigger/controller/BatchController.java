package com.batch.batch_retrigger.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.batch.batch_retrigger.dto.BatchRequest;
import com.batch.batch_retrigger.dto.BatchResult;
import com.batch.batch_retrigger.service.BatchService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/batch")
public class BatchController {
	
	@Autowired
	private BatchService batchService;
	
	@PostMapping("/process")
	public ResponseEntity<BatchResult> processFile(@Valid @RequestBody BatchRequest request) {

		BatchResult result = batchService.process(request.getInputPath(), request.getSuccessPath(), request.getFailurePath(), request.getSkippedPath());

	    //return ResponseEntity.ok("Batch processing completed");
	    return ResponseEntity.ok(result);
	}
	
	
	//	  "inputPath": "D:/Springboot_Projects/input.txt",
	//	  "successPath": "D:/Springboot_Projects/success.txt",
	//	  "failurePath": "D:/Springboot_Projects/failure.txt",
	//	  "skippedPath": "D:/Springboot_Projects/skipped.txt"
	
	
	// For every API hit (batch run), one new correlationId is created.
	
	// to run the jar execute below command in cmd jar path
	// java -jar batch-retrigger-0.0.1-SNAPSHOT.jar
}
