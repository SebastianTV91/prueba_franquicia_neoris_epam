package com.web.franquiciasrest.repository;

import com.web.franquiciasrest.model.Franquicia;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FranquiciaRepository extends ReactiveCrudRepository<Franquicia, Long> {
}
