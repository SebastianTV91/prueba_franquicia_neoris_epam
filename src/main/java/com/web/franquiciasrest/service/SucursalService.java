package com.web.franquiciasrest.service;

import com.web.franquiciasrest.dto.request.SucursalRequestDTO;
import com.web.franquiciasrest.dto.response.SucursalResponseDTO;
import com.web.franquiciasrest.exception.ResourceNotFoundException;
import com.web.franquiciasrest.model.Sucursal;
import com.web.franquiciasrest.repository.FranquiciaRepository;
import com.web.franquiciasrest.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class SucursalService {

    private final FranquiciaRepository franquiciaRepository;
    private final SucursalRepository sucursalRepository;

    public Mono<SucursalResponseDTO> crear(Long franquiciaId, SucursalRequestDTO request) {

        return franquiciaRepository.findById(franquiciaId)

                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe la franquicia con ID:"
                                        + franquiciaId
                        )
                ))

                .flatMap(franquicia -> {

                    Sucursal sucursal = Sucursal.builder()
                            .nombre(request.getNombre().trim())
                            .franquiciaId(franquicia.getId())
                            .build();

                    return sucursalRepository.save(sucursal);
                })

                .map(this::convertirAResponse);
    }

    public Mono<SucursalResponseDTO> actualizar(Long id, SucursalRequestDTO request) {

        return sucursalRepository.findById(id)

                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe la sucursal con ID: " + id
                        )
                ))

                .flatMap(sucursal -> {

                    sucursal.setNombre(request.getNombre().trim());

                    return sucursalRepository.save(sucursal);
                })

                .map(this::convertirAResponse);
    }

    private SucursalResponseDTO convertirAResponse(
            Sucursal sucursal) {

        return SucursalResponseDTO.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombre())
                .franquiciaId(sucursal.getFranquiciaId())
                .build();
    }

}
