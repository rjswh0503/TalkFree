package com.myproject.talkfree.dto.postdto;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String nickname;
    private Long commentCount;
    private Integer likeCount;
    private Integer dislikeCount;
    private LocalDateTime createdAt;

}
