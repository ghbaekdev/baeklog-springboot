package com.beaklog.api.domain;

import lombok.*;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String title;

    @Lob
    private String content;

    // 개발자가 사용할 생성자
    public Post(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
