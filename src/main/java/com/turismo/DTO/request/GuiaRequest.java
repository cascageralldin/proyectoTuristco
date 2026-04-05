package com.turismo.DTO.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class GuiaRequest {

    @NotNull
    @NotEmpty
    private String nombreGuia;

    @NotNull
    @NotEmpty
    private String apellidoGuia;

    private String dniGuia;
    private Float  pago;
    private String celular;
    private String empresa;
}