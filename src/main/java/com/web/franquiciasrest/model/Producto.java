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
@Table("productos")
public class Producto {

    @Id
    private Long id;

    @Column("nombre")
    private String nombre;

    @Column("stock")
    private Integer stock;

    @Column("sucursal_id")
    private Long sucursalId;

}
