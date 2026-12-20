package com.web.franquiciasrest.service;

import com.web.franquiciasrest.entity.Sucursal;
import com.web.franquiciasrest.exception.BusinessException;
import com.web.franquiciasrest.exception.ResourceNotFoundException;
import com.web.franquiciasrest.repository.FranquiciaRepository;
import com.web.franquiciasrest.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class SucursalService {

    private final SucursalRepository sucursalRepository;
    private final FranquiciaRepository franquiciaRepository;

    public Mono<Sucursal> crear(Long franquiciaId, Sucursal sucursal) {

        return franquiciaRepository.findById(franquiciaId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe la franquicia con ID: " + franquiciaId
                        )
                ))
                .flatMap(franquicia ->
                        sucursalRepository.existsByFranquiciaIdAndNombre(
                                        franquiciaId,
                                        sucursal.getNombre()
                                )
                                .flatMap(existe -> {

                                    if (existe) {
                                        return Mono.error(new BusinessException(
                                                "Ya existe una sucursal con ese nombre en esta franquicia"
                                        ));
                                    }

                                    sucursal.setFranquiciaId(franquiciaId);
                                    sucursal.setActiva(true);

                                    return sucursalRepository.save(sucursal);
                                })
                );

    }



}
