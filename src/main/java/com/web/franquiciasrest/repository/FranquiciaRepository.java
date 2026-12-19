package com.web.franquiciasrest.repository;

import com.web.franquiciasrest.entity.Franquicia;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface FranquiciaRepository extends ReactiveCrudRepository<Franquicia, Long> {

    Mono<Franquicia> findByNombre(String nombre);

    Mono<Boolean> existsByNombre(String nombre);

}
