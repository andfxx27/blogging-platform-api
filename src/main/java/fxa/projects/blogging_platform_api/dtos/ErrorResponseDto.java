package fxa.projects.blogging_platform_api.dtos;

import lombok.*;

import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class ErrorResponseDto {
    private String message;
    private Map<String, String> errors;
}
