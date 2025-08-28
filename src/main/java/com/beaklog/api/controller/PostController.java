package com.beaklog.api.controller;

import com.beaklog.api.request.*;
import com.beaklog.api.service.*;
import lombok.*;
import lombok.extern.slf4j.*;
import org.springframework.validation.*;
import org.springframework.web.bind.annotation.*;

import javax.validation.*;
import java.util.*;




@Slf4j
@RestController
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping("/posts")
    public Map<String,String> post(@RequestBody @Valid PostCreate params) {
        postService.write(params);
        return Map.of();

    }

}
