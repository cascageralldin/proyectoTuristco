package com.turismo.DTO.request;

import com.turismo.entity.ClienteCargo;
import com.turismo.entity.Pago;
import com.turismo.entity.ToursGuia;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
public class ReservaRequest {
	@NotNull
	@Min(0)
	private Integer cantidadAdulto;

	@NotNull
	@Min(0)
	private Integer cantidadNino;

	@NotNull
	private BigDecimal precioAdulto;

	@NotNull
	private BigDecimal precioMenores;

	@NotNull
	private ClienteCargo cliente;

	@NotNull
	private ToursGuia toursGuia;

	@NotNull
	private Pago pago;

}
