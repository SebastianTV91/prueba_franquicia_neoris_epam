package com.web.franquiciasrest.controller;

import com.web.franquiciasrest.dto.request.FranquiciaRequestDTO;
import com.web.franquiciasrest.dto.response.FranquiciaResponseDTO;
import com.web.franquiciasrest.service.FranquiciaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/franquicias")
@RequiredArgsConstructor
public class FranquiciaController {

    private final FranquiciaService franquiciaService;

    @PostMapping
    public Mono<ResponseEntity<FranquiciaResponseDTO>> crear(@Valid @RequestBody FranquiciaRequestDTO request) {

        return franquiciaService.crear(request)
                .map(response -> ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(response));

    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<FranquiciaResponseDTO>> actualizar(@PathVariable Long id, @Valid @RequestBody FranquiciaRequestDTO request) {

        return franquiciaService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

}
