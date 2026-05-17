package com.likelion.jwt.domain.post.dto;

import com.likelion.jwt.domain.post.entity.Post;

public record PostResponse(Long id, String title, String content, String author) {

    public static PostResponse from(Post post) {
        return new PostResponse(post.getId(), post.getTitle(), post.getContent(), post.getAuthor());
    }
}
