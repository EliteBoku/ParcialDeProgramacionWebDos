package com.eliteboku.gestionParqueadero.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="tipo_vehiculo")
@Schema(
		name = "TipoVehiculo",
		description = "Entidad que representa los tipos de vehículos disponibles en el parqueadero (por ejemplo: automóvil, motocicleta, bicicleta)."
)
public class TipoVehiculo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="tipo_vehiculo_id")
	@Schema(
			description = "Identificador único del tipo de vehículo.",
			example = "1",
			accessMode = Schema.AccessMode.READ_ONLY
	)
	private Long id;

	@Column(name="nombres", nullable = false, unique = true)
	@Schema(
			description = "Nombre del tipo de vehículo.",
			example = "Automóvil"
	)
	private String nombre;


}
