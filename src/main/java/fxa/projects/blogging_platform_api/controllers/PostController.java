package fxa.projects.blogging_platform_api.controllers;

import fxa.projects.blogging_platform_api.dtos.PostCreateRequestDto;
import fxa.projects.blogging_platform_api.dtos.PostDto;
import fxa.projects.blogging_platform_api.dtos.PostUpdateRequestDto;
import fxa.projects.blogging_platform_api.services.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @PostMapping
    public ResponseEntity<PostDto> createPost(@Valid @RequestBody PostCreateRequestDto requestDto) {
        PostDto postDto = postService.createPost(requestDto);

        return new ResponseEntity<>(postDto, HttpStatus.CREATED);
    }

    @PutMapping("/{postId}")
    public ResponseEntity<PostDto> updatePost(
            @PathVariable Long postId, @Valid @RequestBody PostUpdateRequestDto requestDto) {
        PostDto postDto = postService.updatePost(postId, requestDto);
        if (postDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(postDto, HttpStatus.OK);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<PostDto> deletePost(@PathVariable Long postId) {
        PostDto postDto = postService.deletePost(postId);
        if (postDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostDto> getPost(@PathVariable Long postId) {
        PostDto postDto = postService.getPost(postId);
        if (postDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(postDto, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts(@RequestParam(required = false, defaultValue = "") String term) {
        List<PostDto> postDtos = postService.getPosts(term);

        return new ResponseEntity<>(postDtos, HttpStatus.OK);
    }
}
