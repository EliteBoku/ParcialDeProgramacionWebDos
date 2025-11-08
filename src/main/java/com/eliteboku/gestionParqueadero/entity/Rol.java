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
@Schema(
		name = "Rol",
		description = "Entidad que representa el rol de un usuario dentro del sistema (por ejemplo: ADMIN, CLIENTE, ACOMODADOR)"
)
@Table(name="roles")
public class Rol {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="rol_id")
	@Schema(
			description = "Identificador único del rol",
			example = "1",
			accessMode = Schema.AccessMode.READ_ONLY
	)
	private Long id;
	
	@Column(name="nombres")
	@Schema(
			description = "Nombre del rol asignado al usuario",
			example = "ROLE_ADMIN"
	)
	private String nombre;
}
