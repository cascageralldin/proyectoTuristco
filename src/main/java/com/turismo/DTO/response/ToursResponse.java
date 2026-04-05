package com.turismo.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class ToursResponse {
	private Integer idtours;
    private String  nombreTours;
    private String  descripcion;
    private String  servicios;
    private Date    fechaTours;
    private String  duracionTours;
    private String  estado;

}
