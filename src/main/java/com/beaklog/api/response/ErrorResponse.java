package com.beaklog.api.response;


//    {
//    "code" : "400",
//        "message ": "잘못된 요청입니다."
//        }

import lombok.*;

import java.util.*;

@Getter
@RequiredArgsConstructor
public class ErrorResponse {

    private final String code;
    private final String message;

    private final List<ValidationError> errors = new ArrayList<>();

    public void addValidation(String field, String message) {
        errors.add(new ValidationError(field, message));
    }

    @Getter
    @RequiredArgsConstructor
    public static class ValidationError {
        private final String field;
        private final String message;
    }

}
