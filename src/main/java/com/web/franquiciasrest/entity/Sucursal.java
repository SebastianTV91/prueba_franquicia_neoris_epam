package com.web.franquiciasrest.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("sucursal")
public class Sucursal {

    @Id
    private Long id;

    @Column("franquicia_id")
    private Long franquiciaId;

    private String nombre;

    private String direccion;

    private String ciudad;

    private String telefono;

    private Boolean activa;

    @Column("creado_en")
    private LocalDateTime creadoEn;

}
