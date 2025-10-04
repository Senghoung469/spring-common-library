package commonlibrary.commonlibrary.common.exceptions;

import lombok.Getter;

@Getter
public class ResourceNotFoundException extends BaseException {
    private final String identify;
    private final String className;

    public ResourceNotFoundException(Class<?> clazz, String identify) {
        super(String.format("Resource [%s] with identifier %s not found", clazz.getSimpleName(), identify));
        this.identify = identify;
        this.className = clazz.getSimpleName();
    }

    public ResourceNotFoundException(Class<?> clazz) {
        super(String.format("Resource %s not found", clazz.getSimpleName()));
        this.identify = null;
        this.className = clazz.getSimpleName();
    }
}
