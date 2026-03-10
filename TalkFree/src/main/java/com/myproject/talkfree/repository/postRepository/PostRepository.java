package com.myproject.talkfree.repository.postRepository;

import com.myproject.talkfree.domain.postDomain.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
