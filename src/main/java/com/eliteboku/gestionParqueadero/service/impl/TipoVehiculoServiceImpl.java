package com.eliteboku.gestionParqueadero.service.impl;

import com.eliteboku.gestionParqueadero.entity.TipoVehiculo;
import com.eliteboku.gestionParqueadero.repository.TipoVehiculoRepository;
import com.eliteboku.gestionParqueadero.service.TipoVehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoVehiculoServiceImpl implements TipoVehiculoService {

    @Autowired
    private TipoVehiculoRepository tipoVehiculoRepository;

    @Override
    public List<TipoVehiculo> findAll() {
        List<TipoVehiculo> tiposDeVehiculos = tipoVehiculoRepository.findAll();
        return tiposDeVehiculos;
    }
}
