package com.turismo.entity;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tours")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Tours {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idtours")
	private Integer idtours;

	@Column(name = "nombre_tours", nullable = false, length = 100)
	private String nombreTours;

	@Column(length = 200)
	private String descripcion;

	@Column(length = 100)
	private String servicios;

	@Temporal(TemporalType.DATE)
	@Column(name = "fecha_tours")
	private Date fechaTours;

	@JsonIgnore
	@Column(name = "duracion_tours", length = 50)
	private String duracionTours;

	private String estado;

	@OneToMany(mappedBy = "tours", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ToursGuia> toursGuias;

}
