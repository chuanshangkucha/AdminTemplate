package online.kucha.common.constant;

/**
 * 验证码相关常量
 * @author kucha
 */
public final class CaptchaConstants {
    /** 验证码Session/Model Key */
    public static final String CAPTCHA_KEY = "captcha";
    /** 验证码开关标识 */
    public static final String ENABLED_KEY = "captchaEnabled";
    /** 验证码类型标识 */
    public static final String TYPE_KEY = "captchaType";
    /** 验证码值 */
    public static final String VALIDATE_CODE_KEY = "validateCode";
    /** 验证码错误提示Key */
    public static final String ERROR_KEY = "captchaError";

    private CaptchaConstants() {}
}
