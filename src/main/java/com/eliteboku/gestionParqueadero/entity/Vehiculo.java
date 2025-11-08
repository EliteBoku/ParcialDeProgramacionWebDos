package com.eliteboku.gestionParqueadero.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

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
@Table(name = "vehiculos")
@Schema(name = "Vehiculo", description = "Entidad que representa un vehículo registrado en el parqueadero.")
public class Vehiculo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description = "Identificador único del vehículo", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
	private Long id;

	@NotBlank(message = "La placa es obligatoria")
	@Size(min = 5, max = 6, message = "La placa debe tener entre 5 y 6 caracteres")
	@Column(length = 6, nullable = false, unique = true)
	@Schema(description = "Placa única del vehículo", example = "ABC123")
	private String placa;

	@ManyToOne
	@JoinColumn(name = "tipo_vehiculo_id")
	@Schema(description = "Tipo de vehículo asociado (por ejemplo, carro, moto, camioneta)")
	private TipoVehiculo tipoVehiculoId;

	@Column(name = "hora_entrada", nullable = false)
	@Schema(description = "Fecha y hora de entrada del vehículo al parqueadero", example = "2025-11-08T14:30:00")
	private LocalDateTime horaEntrada;

	@Column(name = "hora_salida")
	@Schema(description = "Fecha y hora de salida del vehículo (puede ser nula si aún está parqueado)", example = "2025-11-08T18:45:00")
	private LocalDateTime horaSalida;

	@NotBlank(message = "La ubicación es obligatoria")
	@Schema(description = "Ubicación del vehículo dentro del parqueadero", example = "Bloque A - Espacio 12")
	private String ubicacion;

	@Enumerated(EnumType.STRING)
	@Schema(description = "Estado actual del vehículo (por ejemplo, EN_PARQUEO, RETIRADO)", example = "EN_PARQUEO")
	private EstadoVehiculo estado;

	@ManyToOne
	@JoinColumn(name = "registrado_por")
	@Schema(description = "Usuario responsable del registro del vehículo")
	private Usuario registradoPor;
}
