package com.linshuo.second_hand.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public Result handleIllegalException(Exception e) {
        String message = e.getMessage();
        return Result.error("400", message != null && !message.isEmpty() ? message : "操作失败");
    }

    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        logger.error("系统异常", e);
        String message = e.getMessage();
        if (message == null || message.isEmpty()) {
            message = e.getClass().getSimpleName();
        }
        if (e.getClass().getName().contains("MyBatis") || e.getClass().getName().contains("PersistenceException")) {
            Throwable cause = e.getCause();
            while (cause != null) {
                String causeMsg = cause.getMessage();
                if (causeMsg != null && !causeMsg.isEmpty()) {
                    message = causeMsg;
                    break;
                }
                cause = cause.getCause();
            }
        }
        return Result.error("500", "系统异常：" + message);
    }
}

