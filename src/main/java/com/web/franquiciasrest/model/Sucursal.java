package com.web.franquiciasrest.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("sucursales")
public class Sucursal {

    @Id
    private Long id;

    @Column("nombre")
    private String nombre;

    @Column("franquicia_id")
    private Long franquiciaId;

}
