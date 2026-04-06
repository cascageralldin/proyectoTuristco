package com.turismo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pago")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pago {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idpago")
	private Integer idpago;

	@Column(name = "metodo_pago", nullable = false)
	private String metodoPago;

	@Column(name = "estado_pago", nullable = false)
	private String estadoPago;

	@JsonIgnore
	@OneToOne(mappedBy = "pago", cascade = CascadeType.ALL)
	private Reserva reserva;

}
