package fxa.projects.blogging_platform_api.mappers;

import fxa.projects.blogging_platform_api.dtos.PostDto;
import fxa.projects.blogging_platform_api.models.Post;

public class PostMapper {
    public static PostDto toDto(Post post) {
        return PostDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .category(post.getCategory())
                .tags(post.getTags())
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .build();
    }
}
