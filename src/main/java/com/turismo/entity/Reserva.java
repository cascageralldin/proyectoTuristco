package com.turismo.entity;

import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "reserva")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idreserva")
	private Integer idreserva;

	@Column(name = "cantidad_adulto")
	private Integer cantidadAdulto;

	@Column(name = "cantidad_nino")
	private Integer cantidadNino;

	@Temporal(TemporalType.DATE)
	@Column(name = "fecha_reserva")
	private Date fechaReserva;

	@Column(name = "total_reserva", precision = 10, scale = 2)
	private BigDecimal totalReserva;

	@Column(name = "precio_adulto", precision = 10, scale = 2)
	private BigDecimal precioAdulto;

	@Column(name = "precio_menores", precision = 10, scale = 2)
	private BigDecimal precioMenores;

	// RELACIONES

	@ManyToOne
	@JoinColumn(name = "cliente_cargo_idcliente")
	private ClienteCargo cliente;

	@ManyToOne
	@JoinColumn(name = "tours_guia_id")
	private ToursGuia toursGuia;

	@OneToOne
	@JoinColumn(name = "pago_idpago")
	private Pago pago;

}
