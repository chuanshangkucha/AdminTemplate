package online.kucha.common.exception.enums;

/**
 * 基础错误码枚举实现。
 * <p>定义系统层面的通用错误（如 404, 500, 401 等）。</p>
 * @author kucha
 */
public interface ErrorCode {
    String getCode();
    String getModule();// 获取错误码字符串
    String getMessage(); // 获取错误描述
    int getStatus();     // 获取对应的 HTTP 状态码

}