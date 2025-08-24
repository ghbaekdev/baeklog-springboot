package com.beaklog.api.controller;

import com.beaklog.api.request.*;
import lombok.extern.slf4j.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;


@Slf4j
@RestController
public class PostController {

    @PostMapping("/posts")
    public String post(@RequestBody PostCreate params) {
        //데이터를 검증하는 이유

        // 1. client
        log.info("params={}", params.toString());
        return "Hello World";
    }

}
