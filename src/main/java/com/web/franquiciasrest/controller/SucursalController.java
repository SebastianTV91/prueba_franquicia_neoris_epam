package com.web.franquiciasrest.controller;

import com.web.franquiciasrest.dto.request.SucursalRequest;
import com.web.franquiciasrest.entity.Sucursal;
import com.web.franquiciasrest.service.SucursalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class SucursalController {

    private final SucursalService sucursalService;

    @PostMapping("/franquicias/{franquiciaId}/sucursales")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Sucursal> crear(@PathVariable Long franquiciaId, @Valid @RequestBody SucursalRequest request) {

        Sucursal sucursal = Sucursal.builder()
                .nombre(request.nombre())
                .direccion(request.direccion())
                .ciudad(request.ciudad())
                .telefono(request.telefono())
                .build();

        return sucursalService.crear(franquiciaId, sucursal);
    }

}
