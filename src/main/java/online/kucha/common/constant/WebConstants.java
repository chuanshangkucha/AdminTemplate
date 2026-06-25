package online.kucha.common.constant;

/**
 * Web/HTTP 交互常量
 */
public final class WebConstants {
    // --- CSRF 相关 ---
    /** CSRF Token Session Key */
    public static final String CSRF_TOKEN = "csrf_token";
    /** CSRF Token 请求头名称 */
    public static final String X_CSRF_TOKEN = "X-CSRF-Token";

    // --- 视图模型属性 Key (ModelAndView / Thymeleaf) ---
    /** 消息提示属性名 */
    public static final String MESSAGE_ATTR = "message";
    /** 错误信息属性名 */
    public static final String ERROR_ATTR = "errorMsg";

    private WebConstants() {}
}
