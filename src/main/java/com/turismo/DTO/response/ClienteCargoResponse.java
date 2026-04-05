package com.turismo.DTO.response;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class ClienteCargoResponse {
	private Integer idcliente;
    private String  dni;
    private String  nombre;
    private String  apellido;
    private String  celular;
    private String  correo;
    private Integer edad;

}
