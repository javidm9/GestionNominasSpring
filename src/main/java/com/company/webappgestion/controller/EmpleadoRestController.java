package com.company.webappgestion.controller;

import com.company.webappgestion.model.entity.Empleado;
import com.company.webappgestion.model.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/empresa")
public class EmpleadoRestController {

    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping("/listar")
    public List<Empleado> listar() {
        return empleadoService.findAll();
    }

    @GetMapping("/{dni}")
    public ResponseEntity<Empleado> buscarPorDni(@PathVariable String dni) {
        Optional<Empleado> opt = empleadoService.findByDni(dni);
        return opt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/salario/{dni}")
    public ResponseEntity<Double> obtenerSalario(@PathVariable String dni) {
        Optional<Empleado> opt = empleadoService.findByDni(dni);
        if (opt.isPresent()) {
            return ResponseEntity.ok(empleadoService.calcularSueldo(opt.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/")
    public ResponseEntity<Empleado> guardar(@RequestBody Empleado empleado) {
        empleadoService.guardarEmpleado(empleado);
        return ResponseEntity.ok(empleado);
    }
}