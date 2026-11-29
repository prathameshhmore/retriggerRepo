package com.batch.batch_retrigger.util;

import java.util.UUID;

public class CorrelationIdUtil {
	
	public static String generate() {
        return UUID.randomUUID().toString();
    }
}
