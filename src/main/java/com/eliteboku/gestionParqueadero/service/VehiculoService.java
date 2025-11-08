package com.eliteboku.gestionParqueadero.service;

import com.eliteboku.gestionParqueadero.entity.Vehiculo;

import java.util.List;
import java.util.Optional;

public interface VehiculoService {

	void registrarVehiculo(Vehiculo vehiculo);

	Vehiculo buscarVehiculo(Long id);

	Optional<Vehiculo> findByPlaca(String placa);

	List<Vehiculo> ListarTodosLosVehiculos();

	void actualizarVehiculo(Long id, Vehiculo vehiculo);

	void eliminarVehiculo(Long id);

	void registrarSalida(Long id, Vehiculo vehiculo);

	void actualizarUbicacion(Long id, Vehiculo vehiculo);

}
