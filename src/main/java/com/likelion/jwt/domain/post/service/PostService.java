package com.likelion.jwt.domain.post.service;

import com.likelion.jwt.domain.post.dto.PostRequest;
import com.likelion.jwt.domain.post.dto.PostResponse;
import com.likelion.jwt.domain.post.entity.Post;
import com.likelion.jwt.domain.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    @Transactional
    public PostResponse create(PostRequest request, String username) {
        Post post = postRepository.save(new Post(request.title(), request.content(), username));
        return PostResponse.from(post);
    }

    @Transactional(readOnly = true)
    public List<PostResponse> list() {
        return postRepository.findAll().stream().map(PostResponse::from).toList();
    }

    @Transactional
    public PostResponse update(Long id, PostRequest request) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글을 찾을 수 없습니다."));
        post.update(request.title(), request.content());
        return PostResponse.from(post);
    }

    @Transactional
    public void delete(Long id) {
        if (!postRepository.existsById(id)) {
            throw new IllegalArgumentException("게시글을 찾을 수 없습니다.");
        }
        postRepository.deleteById(id);
    }
}
