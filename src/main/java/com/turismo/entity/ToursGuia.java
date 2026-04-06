package com.turismo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tours_guia")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ToursGuia {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "tours_idtours", nullable = false)
	@JsonIgnore
	private Tours tours;

	@ManyToOne
	@JoinColumn(name = "guia_idguia", nullable = false)
	@JsonIgnoreProperties("toursGuias")
	private Guia guia;

}
