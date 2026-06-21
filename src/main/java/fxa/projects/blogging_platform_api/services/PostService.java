package fxa.projects.blogging_platform_api.services;

import fxa.projects.blogging_platform_api.dtos.PostCreateRequestDto;
import fxa.projects.blogging_platform_api.dtos.PostDto;
import fxa.projects.blogging_platform_api.dtos.PostUpdateRequestDto;

import java.util.List;

public interface PostService {
    PostDto createPost(PostCreateRequestDto requestDto);

    PostDto updatePost(Long postId, PostUpdateRequestDto requestDto);

    PostDto deletePost(Long postId);

    PostDto getPost(Long postId);

    List<PostDto> getPosts(String term);
}
