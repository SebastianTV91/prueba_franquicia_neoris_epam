package com.web.franquiciasrest.repository;

import com.web.franquiciasrest.model.Sucursal;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SucursalRepository extends ReactiveCrudRepository<Sucursal, Long> {
}
