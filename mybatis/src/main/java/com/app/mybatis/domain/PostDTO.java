package com.app.mybatis.domain;

import com.app.mybatis.enums.PostStatus;
import lombok.Data;

@Data
public class PostDTO {
    private Long id;
    private String postTitle;
    private String postContent;
    private PostStatus postStatus; // 열거형
    private Long postReadCount;
    private Long memberId;
    private String memberEmail;
    private String memberName;
}
