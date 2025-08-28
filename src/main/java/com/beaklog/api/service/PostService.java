package com.beaklog.api.service;

import com.beaklog.api.domain.*;
import com.beaklog.api.repository.*;
import com.beaklog.api.request.*;
import lombok.*;
import lombok.extern.slf4j.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;

@Slf4j
@Service
@RequiredArgsConstructor
@Getter
public class PostService {


    private final PostRepository postRepository;

    public void write(PostCreate postCreate) {
//        postCreate -> Entity 형태로
            Post post = new Post(postCreate.getTitle(), postCreate.getContent());


        postRepository.save(post);
    }
}
