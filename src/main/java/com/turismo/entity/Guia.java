package com.turismo.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "guia")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Guia {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idguia")
	private Integer idguia;

	@Column(name = "nombre_guia", nullable = false, length = 100)
	private String nombreGuia;

	@Column(name = "apellido_guia", nullable = false, length = 100)
	private String apellidoGuia;

	@Column(name = "dni_guia", length = 8)
	private String dniGuia;

	private Float pago;

	@Column(length = 9)
	private String celular;

	@Column(length = 50)
	private String empresa;

	@JsonIgnore
	@OneToMany(mappedBy = "guia", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ToursGuia> toursGuias;

}
