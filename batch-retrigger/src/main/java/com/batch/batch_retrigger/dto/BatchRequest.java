package com.batch.batch_retrigger.dto;

import jakarta.validation.constraints.NotBlank;

public class BatchRequest {
	
	@NotBlank
	private String inputPath;
	
	@NotBlank
    private String successPath;
	
	@NotBlank
    private String failurePath;
	
	@NotBlank
    private String skippedPath;
    
	public String getInputPath() {
		return inputPath;
	}
	public void setInputPath(String inputPath) {
		this.inputPath = inputPath;
	}
	public String getSuccessPath() {
		return successPath;
	}
	public void setSuccessPath(String successPath) {
		this.successPath = successPath;
	}
	public String getFailurePath() {
		return failurePath;
	}
	public void setFailurePath(String failurePath) {
		this.failurePath = failurePath;
	}
	public String getSkippedPath() {
		return skippedPath;
	}
	public void setSkippedPath(String skippedPath) {
		this.skippedPath = skippedPath;
	}
}
