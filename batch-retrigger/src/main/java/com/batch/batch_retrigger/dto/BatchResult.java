package com.batch.batch_retrigger.dto;

public class BatchResult {
	
	private String correlationId;
    private int totalRecords;
    private int successCount;
    private int failureCount;
    private int skippedCount;
    private long executionTimeMs;
    
	public String getCorrelationId() {
		return correlationId;
	}
	public void setCorrelationId(String correlationId) {
		this.correlationId = correlationId;
	}
	public int getTotalRecords() {
		return totalRecords;
	}
	public void setTotalRecords(int totalRecords) {
		this.totalRecords = totalRecords;
	}
	public int getSuccessCount() {
		return successCount;
	}
	public void setSuccessCount(int successCount) {
		this.successCount = successCount;
	}
	public int getFailureCount() {
		return failureCount;
	}
	public void setFailureCount(int failureCount) {
		this.failureCount = failureCount;
	}
	public int getSkippedCount() {
		return skippedCount;
	}
	public void setSkippedCount(int skippedCount) {
		this.skippedCount = skippedCount;
	}
	public long getExecutionTimeMs() {
		return executionTimeMs;
	}
	public void setExecutionTimeMs(long executionTimeMs) {
		this.executionTimeMs = executionTimeMs;
	}
	
	public BatchResult(String correlationId, int totalRecords, int successCount, int failureCount, int skippedCount,
			long executionTimeMs) {
		this.correlationId = correlationId;
		this.totalRecords = totalRecords;
		this.successCount = successCount;
		this.failureCount = failureCount;
		this.skippedCount = skippedCount;
		this.executionTimeMs = executionTimeMs;
	}
	
	public BatchResult() {
		// TODO Auto-generated constructor stub
	}
    
    

}
