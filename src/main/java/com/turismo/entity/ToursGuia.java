package com.turismo.entity;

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
	private Tours tours;

	@ManyToOne
	@JoinColumn(name = "guia_idguia", nullable = false)
	private Guia guia;

}
