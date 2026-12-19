package com.web.franquiciasrest.service;

import com.web.franquiciasrest.entity.Franquicia;
import com.web.franquiciasrest.exception.BusinessException;
import com.web.franquiciasrest.repository.FranquiciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FranquiciaService {

    private final FranquiciaRepository franquiciaRepository;

    public Mono<Franquicia> crear(Franquicia franquicia) {

        return franquiciaRepository.existsByNombre(franquicia.getNombre())
                .flatMap(existe -> {

                    if (existe) {
                        return Mono.error(new BusinessException(
                                "Ya existe una franquicia con ese nombre"
                        ));
                    }

                    franquicia.setActiva(true);

                    return franquiciaRepository.save(franquicia);

                });

    }

}
