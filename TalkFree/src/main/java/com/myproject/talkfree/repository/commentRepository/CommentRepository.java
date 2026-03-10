package com.myproject.talkfree.repository.commentRepository;

import com.myproject.talkfree.domain.commentDomain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {

}
