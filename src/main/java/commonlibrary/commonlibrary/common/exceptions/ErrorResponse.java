package commonlibrary.commonlibrary.common.exceptions;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        LocalDateTime timestamp,
        String path,
        String message,
        int statusCode,
        String details
) {
    public ErrorResponse(final String path, final String message, final int statusCode, final String details) {
        this(LocalDateTime.now(), path, message, statusCode, details);
    }
}
