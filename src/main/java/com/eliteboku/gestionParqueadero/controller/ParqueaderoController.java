package com.eliteboku.gestionParqueadero.controller;

import com.eliteboku.gestionParqueadero.entity.TipoVehiculo;
import com.eliteboku.gestionParqueadero.repository.TipoVehiculoRepository;
import com.eliteboku.gestionParqueadero.service.TipoVehiculoService;
import com.eliteboku.gestionParqueadero.service.VehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.eliteboku.gestionParqueadero.entity.Vehiculo;

import java.util.Collections;
import java.util.List;

@Tag(name = "Controlador de parquederos de vehiculos", description = "Controlador para gestionar los vehiculos parqueados")
@Controller
public class ParqueaderoController {

	@Autowired
	private TipoVehiculoService tipoVehiculoService;

	@Autowired
	private VehiculoService vehiculoService;

	@Operation(summary = "Página de login", description = "Muestra el formulario de inicio de sesión")
	@GetMapping("/login")
    public String login() {
        return "login";
    }

	@Operation(summary = "Home", description = "Página principal de la aplicación")
	 @GetMapping("/")
	 public String index() {
	      return "home";
	 }

	@Operation(summary = "Acceso denegado", description = "Página que se muestra cuando el usuario no tiene permisos")
	@GetMapping("/errores/403")
	public String accesoDenegado(Model model, Authentication auth) {
		if (auth != null) {
			model.addAttribute("username", auth.getName());
			model.addAttribute("roles", auth.getAuthorities());
		}
		model.addAttribute("mensaje", "No tienes permisos para acceder a esta página.");
		return "errores/403";

	}

	@Operation(summary = "Formulario registrar vehículo", description = "Devuelve la vista con el formulario para crear un nuevo vehículo")
	 @GetMapping("/registrar")
	 public String crear(Model model) {
		 // 1. Objeto vacío para th:object="${vehiculo}"
		 model.addAttribute("vehiculo", new Vehiculo());

		 // 2. Lista para el <select th:each="tipo : ${tiposVehiculo}"
		 List<TipoVehiculo> tipos = tipoVehiculoService.findAll();
		 model.addAttribute("tiposVehiculo", tipos != null ? tipos : Collections.emptyList());

	     return "registrar";
	 }

	@Operation(summary = "Listado de vehículos (vista)", description = "Devuelve la vista que muestra todos los vehículos parqueados")
	 @GetMapping("/visualizar")
	 public String visualizar(Model model) {
		List<Vehiculo> vehiculos = vehiculoService.ListarTodosLosVehiculos();
		model.addAttribute("vehiculos",vehiculos);
		return "visualizar";
	 }

	@Operation(summary = "Formulario editar vehículo", description = "Muestra la vista para editar los datos de un vehículo")
	 @GetMapping("/editar/{id}")
	 public String editar(@PathVariable Long id, Model model) {
		Vehiculo vehiculo = vehiculoService.buscarVehiculo(id);
		model.addAttribute("vehiculo", vehiculo);
		model.addAttribute("tiposVehiculo", tipoVehiculoService.findAll());
		return "editar";
	 }

	@Operation(summary = "Registrar vehículo", description = "Valida y registra un nuevo vehículo; si hay errores vuelve al formulario")
	 @PostMapping("/registrar")
	public String regristar(@Valid @ModelAttribute Vehiculo vehiculo,
						  BindingResult bindingResult,
						  Model model) {
		 if (vehiculo.getPlaca() != null) vehiculo.setPlaca(vehiculo.getPlaca().trim().toUpperCase());

		 if (vehiculo.getTipoVehiculoId() == null || vehiculo.getTipoVehiculoId().getId() == null) {
			 bindingResult.rejectValue("tipoVehiculoId", "NotNull", "Seleccione un tipo de vehículo");
		 }

		 vehiculoService.findByPlaca(vehiculo.getPlaca()).ifPresent(existing -> {
			 bindingResult.rejectValue("placa", "Duplicate.placa", "La placa ya está registrada");
		 });

		 if (bindingResult.hasErrors()) {
			 model.addAttribute("tiposVehiculo", tipoVehiculoService.findAll());
			 return "registrar";
		 }
		 vehiculoService.registrarVehiculo(vehiculo);
		 return "redirect:/visualizar";
	}

	@Operation(summary = "Actualizar vehículo", description = "Actualiza los datos de un vehículo existente")
	@PostMapping("/editar/{id}")
	public String editarVehiculo(@PathVariable Long id, @Valid @ModelAttribute Vehiculo vehiculo,
								 BindingResult bindingResult,
								 Model model) {
		if (vehiculo.getTipoVehiculoId() == null || vehiculo.getTipoVehiculoId().getId() == null) {
			bindingResult.rejectValue("tipoVehiculoId", "NotNull", "Seleccione un tipo de vehículo");
		}
		vehiculoService.findByPlaca(vehiculo.getPlaca()).ifPresent(existing -> {
			if (!existing.getId().equals(id)) {
				bindingResult.rejectValue("placa", "Duplicate.placa", "La placa ya está registrada por otro vehículo");
			}
		});

		if (bindingResult.hasErrors()) {
			model.addAttribute("tiposVehiculo", tipoVehiculoService.findAll());
			return "registrar";
		}
		vehiculoService.actualizarVehiculo(id, vehiculo);
		return "redirect:/visualizar";
	}

	@Operation(summary = "Formulario editar ubicación", description = "Muestra la vista para actualizar solo la ubicación del vehículo")
	@GetMapping("/editarUbicaion/{id}")
	public String editarUbicacion(@PathVariable Long id, Model model) {
		Vehiculo vehiculo = vehiculoService.buscarVehiculo(id);
		model.addAttribute("vehiculo", vehiculo);
		model.addAttribute("tiposVehiculo", tipoVehiculoService.findAll());
		return "editarUbicacion";
	}

	@Operation(summary = "Formulario registrar salida", description = "Muestra la vista para registrar la salida de un vehículo")
	@GetMapping("/registrarSalida/{id}")
	public String registrarSalida(@PathVariable Long id, Model model) {
		Vehiculo vehiculo = vehiculoService.buscarVehiculo(id);
		model.addAttribute("vehiculo",vehiculo);
		model.addAttribute("tiposVehiculo", tipoVehiculoService.findAll());
		return "registrarSalida";
	}

	@Operation(summary = "Actualizar ubicación (submit)", description = "Actualiza únicamente la ubicación del vehículo")
	@PostMapping("/editarUbicacion/{id}")
	public String editarUbicacion(@PathVariable Long id, @Valid @ModelAttribute Vehiculo vehiculo,
								 BindingResult bindingResult,
								 Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("tiposVehiculo", tipoVehiculoService.findAll());
			return "editarUbicacion";
		}
		vehiculoService.actualizarUbicacion(id, vehiculo);
		return "redirect:/visualizar";
	}

	@Operation(summary = "Registrar salida (submit)", description = "Registra la salida del vehículo y actualiza su estado")
	@PostMapping("/registrarSalida/{id}")
	public String registrarSalida(@PathVariable Long id, @Valid @ModelAttribute Vehiculo vehiculo,
								 BindingResult bindingResult,
								 Model model){
		if (bindingResult.hasErrors()) {
			model.addAttribute("tiposVehiculo", tipoVehiculoService.findAll());
			return "registrarSalida";
		}
		vehiculoService.registrarSalida(id, vehiculo);
		return "redirect:/visualizar";
	}

	@Operation(summary = "Eliminar vehículo", description = "Elimina un vehículo por su id")
	@GetMapping("/eliminar/{id}")
	public String eliminarVehiculo(@PathVariable Long id) {
		vehiculoService.eliminarVehiculo(id);
		return "redirect:/visualizar";
	}
}
