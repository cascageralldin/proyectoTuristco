package com.turismo.DTO.request;
 
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
 
@Data
@Builder
@AllArgsConstructor
public class ClienteCargoRequest {
 
    @NotNull
    @NotEmpty
    private String dni;
 
    @NotNull
    @NotEmpty
    private String nombre;
 
    @NotNull
    @NotEmpty
    private String apellido;
 
    private String  celular;
    private String  correo;
    private Integer edad;
}