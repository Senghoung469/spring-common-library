package commonlibrary.commonlibrary.common.exceptions;

import lombok.Getter;

@Getter
public abstract class BaseException extends RuntimeException {
    protected BaseException(String message) {
        super(message);
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
    }

}
