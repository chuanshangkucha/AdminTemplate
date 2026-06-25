package online.kucha.common.exception.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FileErrorEnum {

    UPLOAD_IO_ERROR("FILE", "UPLOAD_IO_ERROR", "文件上传失败", 500),
    UPLOAD_EXCEED_MAXSIZE("FILE","FILE_NAME_TOO_LONG","超出文件名长度限制",400),
    FILE_SIZE_LIMIT_EXCEEDED_EXCEPTION("FILE","FILE_SIZE_LIMIT_EXCEEDED_EXCEPTION","超出文件大小限制",400),
    FILE_NAME_TOO_LONG("FILE", "FILE_NAME_TOO_LONG", "文件名长度超出限制", 400),
    FILE_SIZE_EXCEEDED("FILE", "FILE_SIZE_EXCEEDED", "文件大小超出限制", 400),
    FILE_INVALID_EXTENSION("FILE", "FILE_INVALID_EXTENSION", "不支持的文件格式", 400),
    //// 新写法：结构化数据作为动态详情传入
    //String allowed = String.join(", ", "jpg", "png");
    //throw new BusinessException(
    //    FileErrorEnum.INVALID_EXTENSION,
    //    String.format("文件[%s]后缀[%s]不正确，允许格式: [%s]", filename, extension, allowed)
    //);
    INVALID_FILE_TYPE("FILE","INVALID_FILE_TYPE","不支持的文件格式",400),
    NOT_FOUND("FILE","NOT_FOUND", "资源不存在", 404),
    FILE_IO_ERROR("FILE","FILE_IO_ERROR", "文件读写异常", 500);

    private final String module;
    private final String code;
    private final String message;
    private final int status;
}
