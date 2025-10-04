package commonlibrary.commonlibrary.common.exceptions;

import lombok.Getter;

@Getter
public class UnauthorizedException extends BaseException {
    public UnauthorizedException(String message) {
        super(message);
    }

    public UnauthorizedException(String message, Throwable cause) {
        super(message, cause);
    }
}
