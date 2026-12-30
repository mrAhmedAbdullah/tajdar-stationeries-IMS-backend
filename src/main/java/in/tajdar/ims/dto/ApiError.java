package in.tajdar.ims.dto;

import java.time.Instant;
import java.util.Map;

public record ApiError(int result, String error, String message, Instant timestamp, Map<String, String> fieldErrors) {
}
