package com.turismo.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GuiaResponse {
    private Integer idguia;
    private String  nombreGuia;
    private String  apellidoGuia;
    private String  dniGuia;
    private Float   pago;
    private String  celular;
    private String  empresa;
}