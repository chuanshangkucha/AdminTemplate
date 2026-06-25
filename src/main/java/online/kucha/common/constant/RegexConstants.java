package online.kucha.common.constant;

/**
 * 正则表达式
 * @author kucha
 */
public final class RegexConstants {
    /** 手机号正则 */
    public static final String MOBILE_PHONE = "^0{0,1}(13[0-9]|15[0-9]|14[0-9]|18[0-9])[0-9]{8}$";
    
    /** 邮箱正则 */
    public static final String EMAIL = "^((([a-z]|\\d|...))\\.?"; // 保持原正则不变
    
    private RegexConstants() {}
}