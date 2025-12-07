package io.msmsm0320.deoldam.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;


@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseResponse<T> {

    private final BaseStatus status;
    private final String code;
    private final String message;
    private final T data;

    @Builder
    private BaseResponse(BaseStatus status, String code, String message, T data) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> BaseResponse<T> ok(T data) {
        return BaseResponse.<T>builder()
            .status(BaseStatus.OK)
            .data(data)
            .build();
    }

    public static BaseResponse<Void> error(String code, String message) {
        return BaseResponse.<Void>builder()
            .status(BaseStatus.ERROR)
            .code(code)
            .message(message)
            .build();
    }
}

