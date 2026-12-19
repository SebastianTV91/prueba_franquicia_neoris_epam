package com.web.franquiciasrest.controller;

import com.web.franquiciasrest.dto.request.FranquiciaRequest;
import com.web.franquiciasrest.entity.Franquicia;
import com.web.franquiciasrest.service.FranquiciaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/franquicias")
@RequiredArgsConstructor
public class FranquiciaController {

    private final FranquiciaService franquiciaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Franquicia> crear(@Valid @RequestBody FranquiciaRequest request) {

        Franquicia franquicia = Franquicia.builder()
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .build();

        return franquiciaService.crear(franquicia);
    }

}
