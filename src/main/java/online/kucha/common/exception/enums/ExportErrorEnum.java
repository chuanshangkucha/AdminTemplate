package online.kucha.common.exception.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ExportErrorEnum implements ErrorCode {
    EXPORT_FAILED("EXPORT","FAILED", "文件导出失败", 500),
    EXCEL_HEADER_EMPTY("EXPORT","EXCEL_HEADER_EMPTY", "Excel标题行为空", 400),
    EXCEL_DATA_EMPTY("EXPORT","EXCEL_DATA_EMPTY", "导出数据不能为空", 400);



    private final String module;
    private final String code;
    private final String message;
    private final int status;
}