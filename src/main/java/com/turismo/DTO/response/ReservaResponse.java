package com.turismo.DTO.response;

import com.turismo.entity.ClienteCargo;
import com.turismo.entity.Pago;
import com.turismo.entity.ToursGuia;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.Date;
 
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class ReservaResponse {
	private Integer     idreserva;
    private Integer     cantidadAdulto;
    private Integer     cantidadNino;
    private Date        fechaReserva;
    private BigDecimal  totalReserva;
    private BigDecimal  precioAdulto;
    private BigDecimal  precioMenores;
    private ClienteCargo cliente;
    private ToursGuia   toursGuia;
    private Pago        pago;
	

}
