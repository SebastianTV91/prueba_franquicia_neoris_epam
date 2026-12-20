package com.web.franquiciasrest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FranquiciaResponseDTO {

    private Long id;
    private String nombre;

}
