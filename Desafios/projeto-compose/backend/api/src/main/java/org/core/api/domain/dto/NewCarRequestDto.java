package org.core.api.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewCarRequestDto {
    @NotBlank(message = "Name is necessary")
    @JsonProperty(namespace = "name")
    private String name;

    @NotBlank(message = "Car color is necessary")
    @JsonProperty(namespace = "color")
    private String color;
}
