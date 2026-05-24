package com.example.bai1.aspect;

import org.springframework.stereotype.Component;

@Component
public class MessageContext {
    private static final ThreadLocal<String> messageHolder = new ThreadLocal<>();

    public static void setMessage(String message) {
        messageHolder.set(message);
    }

    public static String getMessage() {
        String msg = messageHolder.get();
        messageHolder.remove(); // tránh rò rỉ dữ liệu giữa các request
        return msg;
    }
}
