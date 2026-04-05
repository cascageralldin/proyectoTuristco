package com.turismo.DTO.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import java.util.Date;

@Data
@Builder
@AllArgsConstructor
public class ToursRequest {

    @NotNull
    @NotEmpty
    private String nombreTours;

    private String descripcion;
    private String servicios;
    private Date   fechaTours;
    private String duracionTours;
    private String estado;
}