package com.web.franquiciasrest.controller;

import com.web.franquiciasrest.dto.request.SucursalRequestDTO;
import com.web.franquiciasrest.dto.response.SucursalResponseDTO;
import com.web.franquiciasrest.service.SucursalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SucursalController {

    private final SucursalService sucursalService;

    @PostMapping("/franquicias/{franquiciaId}/sucursales")
    public Mono<ResponseEntity<SucursalResponseDTO>> crear(@PathVariable Long franquiciaId, @Valid @RequestBody SucursalRequestDTO request) {

        return sucursalService.crear(franquiciaId, request)
                .map(response -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response));
    }

    @PutMapping("/sucursales/{id}")
    public Mono<ResponseEntity<SucursalResponseDTO>> actualizar(@PathVariable Long id, @Valid @RequestBody SucursalRequestDTO request) {

        return sucursalService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

}
