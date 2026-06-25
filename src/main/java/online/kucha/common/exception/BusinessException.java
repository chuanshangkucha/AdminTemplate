package online.kucha.common.exception;

import lombok.Getter;
import online.kucha.common.exception.enums.ErrorCode;

public class BusinessException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    @Getter
    private final ErrorCode errorCode;

    public BusinessException(ErrorCode errorCode) {
        super(safeGetMessage(errorCode));
        this.errorCode = errorCode;
    }

    public BusinessException(ErrorCode errorCode, String dynamicDetail) {
        super(buildMessage(errorCode, dynamicDetail));
        this.errorCode = errorCode;
    }

    public BusinessException(ErrorCode errorCode, Throwable cause) {
        super(safeGetMessage(errorCode), cause);
        this.errorCode = errorCode;
    }

    public BusinessException(ErrorCode errorCode, String dynamicDetail, Throwable cause) {
        super(buildMessage(errorCode, dynamicDetail), cause);
        this.errorCode = errorCode;
    }
    /**
     * 便捷方法：获取模块标识
     * 避免调用方每次都写 e.getErrorCode().getModule()
     */
    public String getModule() {
        return errorCode != null ? errorCode.getModule() : "UNKNOWN";
    }
    private static String safeGetMessage(ErrorCode errorCode) {
        return (errorCode != null && errorCode.getMessage() != null)
                ? errorCode.getMessage()
                : "UNKNOWN_ERROR";
    }

    private static String buildMessage(ErrorCode errorCode, String dynamicDetail) {
        String base = safeGetMessage(errorCode);
        return (dynamicDetail != null && !dynamicDetail.isEmpty())
                ? base + ": " + dynamicDetail
                : base;
    }
}
