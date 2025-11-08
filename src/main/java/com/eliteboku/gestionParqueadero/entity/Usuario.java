package com.eliteboku.gestionParqueadero.entity;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name ="usuarios")
@Schema(name = "Usuario", description = "Entidad que representa un usuario del sistema (credenciales y roles).")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="usuario_id")
	@Schema(description = "Identificador único del usuario", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
	private Long id;

	@Column (unique = true, nullable=false)
	@Schema(description = "Nombre de usuario único usado para el login", example = "admin")
	private String username;

	@Column(nullable=false)
	@Schema(description = "Contraseña del usuario (no se debe exponer en responses; solo para envío/creación)", example = "P@ssw0rd", accessMode = Schema.AccessMode.WRITE_ONLY)
	private String password;

	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "usuario_rol",
			joinColumns = @JoinColumn(name = "usuario_id"),
			inverseJoinColumns = @JoinColumn(name = "rol_id"))
	@Schema(description = "Conjunto de roles asignados al usuario", implementation = java.util.Set.class)
	private Set<Rol> roles = new HashSet<>();
}

