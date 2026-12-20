package com.web.franquiciasrest.repository;

import com.web.franquiciasrest.entity.Sucursal;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface SucursalRepository extends ReactiveCrudRepository<Sucursal, Long> {

    Flux<Sucursal> findByFranquiciaId(Long franquiciaId);

    Mono<Sucursal> findByFranquiciaIdAndNombre(Long franquiciaId, String nombre);

    Mono<Boolean> existsByFranquiciaIdAndNombre(Long franquiciaId, String nombre);

}
