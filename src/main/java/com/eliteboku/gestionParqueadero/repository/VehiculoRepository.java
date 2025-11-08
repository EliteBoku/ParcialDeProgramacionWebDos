package com.eliteboku.gestionParqueadero.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eliteboku.gestionParqueadero.entity.Vehiculo;

import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    Optional<Vehiculo> findByPlaca(String placa);
}
