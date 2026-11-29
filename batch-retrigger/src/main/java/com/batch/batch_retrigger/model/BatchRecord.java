package com.batch.batch_retrigger.model;

public class BatchRecord {
	
	private String recordId;
    private String status;
    private int retryCount;
    
    // retry increment
    public void incrementRetry() {
        this.retryCount++;
    }

	public String getRecordId() {
		return recordId;
	}

	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getRetryCount() {
		return retryCount;
	}

	public void setRetryCount(int retryCount) {
		this.retryCount = retryCount;
	}

	public BatchRecord(String recordId, String status, int retryCount) {
		this.recordId = recordId;
		this.status = status;
		this.retryCount = retryCount;
	}

	public BatchRecord() {
		// TODO Auto-generated constructor stub
	}
    

}
