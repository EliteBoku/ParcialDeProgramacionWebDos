package com.eliteboku.gestionParqueadero.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eliteboku.gestionParqueadero.entity.EstadoVehiculo;
import com.eliteboku.gestionParqueadero.entity.TipoVehiculo;
import com.eliteboku.gestionParqueadero.entity.Vehiculo;
import com.eliteboku.gestionParqueadero.repository.TipoVehiculoRepository;
import com.eliteboku.gestionParqueadero.repository.UserRepository;
import com.eliteboku.gestionParqueadero.repository.VehiculoRepository;
import com.eliteboku.gestionParqueadero.service.VehiculoService;

import jakarta.transaction.Transactional;

@Service
public class VehiculoServiceImpl implements VehiculoService {
	@Autowired
	private VehiculoRepository vehiculoRepository;

	@Autowired
	private TipoVehiculoRepository tipoVehiculoRepository;

	@Override
	public void registrarVehiculo(Vehiculo vehiculo) {
		vehiculoRepository.save(vehiculo);
	}

	@Override
	public Vehiculo buscarVehiculo(Long vehiculId) {
		Vehiculo vehiculo = vehiculoRepository.findById(vehiculId).orElse(null);
		return vehiculo;
	}

	@Override
	public Optional<Vehiculo> findByPlaca(String placa) {
		return vehiculoRepository.findByPlaca(placa);
	}

	@Override
	public void actualizarVehiculo(Long id, Vehiculo vehiculo) {
		Vehiculo v = vehiculoRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Vehículo no encontrado: " + id));

		v.setPlaca(vehiculo.getPlaca());
		v.setTipoVehiculoId(vehiculo.getTipoVehiculoId());
		v.setHoraEntrada(vehiculo.getHoraEntrada());
		v.setHoraSalida(vehiculo.getHoraSalida());
		v.setUbicacion(vehiculo.getUbicacion());

		vehiculoRepository.save(v);
	}

	@Override
	public void eliminarVehiculo(Long id) {
		vehiculoRepository.deleteById(id);
	}

	@Override
	public List<Vehiculo> ListarTodosLosVehiculos() {
		List<Vehiculo> vehiculos = vehiculoRepository.findAll();
		return vehiculos;
	}

	@Override
	public void registrarSalida(Long id, Vehiculo vehiculo) {
		Vehiculo v = vehiculoRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Vehículo no encontrado: " + id));
		v.setHoraSalida(vehiculo.getHoraSalida());
		vehiculoRepository.save(v);
	}

	@Override
	public void actualizarUbicacion(Long id, Vehiculo vehiculo) {
		Vehiculo v = vehiculoRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Vehículo no encontrado: " + id));
		v.setUbicacion(vehiculo.getUbicacion());
		vehiculoRepository.save(v);
	}


}