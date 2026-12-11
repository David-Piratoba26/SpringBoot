package com.carreful.web.Controller;

import com.carreful.web.model.Empleado;
import com.carreful.web.repository.EmpleadoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
	
	private final EmpleadoRepository empleadoRepository;
	
	//INYECCION DE DEPENDENCIAS
	public EmpleadoController(EmpleadoRepository empleadoRepository) {
		
		this.empleadoRepository = empleadoRepository;
	}
	
	@GetMapping
	//CODIGO QUE HACE EL SELECT
	public List<Empleado> listarEmpleados(){
		
		return empleadoRepository.findAll();
	}

}
