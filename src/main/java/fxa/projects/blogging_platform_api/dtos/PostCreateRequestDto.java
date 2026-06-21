package fxa.projects.blogging_platform_api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class PostCreateRequestDto {
    @NotBlank(message = "Title cannot be blank")
    @Size(min = 10, max = 255, message = "Title must be between 10 and 255 characters")
    private String title;

    @NotBlank(message = "Content cannot be blank")
    @Size(min = 10, max = 255, message = "Content must be between 10 and 255 characters")
    private String content;

    @NotBlank(message = "Category cannot be blank")
    @Size(min = 10, max = 255, message = "Category must be between 10 and 255 characters")
    private String category;

    @NotNull(message = "Tags cannot be null")
    @Size(min = 1, message = "Provide at least one tag")
    private List<@NotBlank(message = "Tag value cannot be blank") String> tags;
}
