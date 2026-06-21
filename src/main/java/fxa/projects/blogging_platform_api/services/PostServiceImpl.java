package fxa.projects.blogging_platform_api.services;

import fxa.projects.blogging_platform_api.dtos.PostCreateRequestDto;
import fxa.projects.blogging_platform_api.dtos.PostDto;
import fxa.projects.blogging_platform_api.dtos.PostUpdateRequestDto;
import fxa.projects.blogging_platform_api.mappers.PostMapper;
import fxa.projects.blogging_platform_api.models.Post;
import fxa.projects.blogging_platform_api.repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;

    @Override
    public PostDto createPost(PostCreateRequestDto requestDto) {
        Post post = Post.builder()
                .title(requestDto.getTitle())
                .content(requestDto.getContent())
                .category(requestDto.getCategory())
                .tags(requestDto.getTags())
                .build();

        postRepository.save(post);

        return PostMapper.toDto(post);
    }

    @Override
    public PostDto updatePost(Long postId, PostUpdateRequestDto requestDto) {
        Post post = postRepository.findById(postId).orElse(null);
        if (post == null) {
            return null;
        }

        post.setTitle(requestDto.getTitle());
        post.setContent(requestDto.getContent());
        post.setCategory(requestDto.getCategory());
        post.setTags(requestDto.getTags());

        postRepository.save(post);

        return PostMapper.toDto(post);
    }

    @Override
    public PostDto deletePost(Long postId) {
        Post post = postRepository.findById(postId).orElse(null);
        if (post == null) {
            return null;
        }

        postRepository.delete(post);

        return PostMapper.toDto(post);
    }

    @Override
    public PostDto getPost(Long postId) {
        Post post = postRepository.findById(postId).orElse(null);
        if (post == null) {
            return null;
        }

        return PostMapper.toDto(post);
    }

    @Override
    public List<PostDto> getPosts(String term) {
        List<Post> posts =
                postRepository
                        .findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                                term, term, term);
        return posts.stream().map(PostMapper::toDto).toList();
    }
}
