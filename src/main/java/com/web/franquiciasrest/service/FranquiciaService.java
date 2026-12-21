package com.web.franquiciasrest.service;

import com.web.franquiciasrest.dto.request.FranquiciaRequestDTO;
import com.web.franquiciasrest.dto.response.FranquiciaResponseDTO;
import com.web.franquiciasrest.exception.ResourceNotFoundException;
import com.web.franquiciasrest.model.Franquicia;
import com.web.franquiciasrest.repository.FranquiciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FranquiciaService {

    private final FranquiciaRepository franquiciaRepository;

    public Mono<FranquiciaResponseDTO> crear(FranquiciaRequestDTO request) {

        Franquicia franquicia = Franquicia.builder()
                .nombre(request.getNombre().trim())
                .build();

        return franquiciaRepository.save(franquicia)
                .map(this::convertirAResponse);

    }

    public Mono<FranquiciaResponseDTO> actualizar(Long id, FranquiciaRequestDTO request) {

        return franquiciaRepository.findById(id)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe la franquicia con ID: " + id
                        )
                ))

                .flatMap(franquicia -> {

                    franquicia.setNombre(request.getNombre().trim());

                    return franquiciaRepository.save(franquicia);
                })
                .map(this::convertirAResponse);
    }

    private FranquiciaResponseDTO convertirAResponse(
            Franquicia franquicia) {

        return FranquiciaResponseDTO.builder()
                .id(franquicia.getId())
                .nombre(franquicia.getNombre())
                .build();
    }

}
