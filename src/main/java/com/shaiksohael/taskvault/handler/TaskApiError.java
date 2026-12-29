package com.shaiksohael.taskvault.handler;

import java.time.Instant;
import java.util.Map;

public record TaskApiError(Instant timestamp, int status, String message, Map<String, String> fields) {
}
