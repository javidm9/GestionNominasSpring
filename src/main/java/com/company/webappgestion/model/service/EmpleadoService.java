package com.company.webappgestion.model.service;

import com.company.webappgestion.model.entity.Empleado;
import com.company.webappgestion.model.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public List<Empleado> findAll() {
        return empleadoRepository.findAll();
    }

    public Optional<Empleado> findByDni(String dni) {
        return empleadoRepository.findById(dni);
    }

    public void guardarEmpleado(Empleado empleado) {
        empleadoRepository.save(empleado);
    }

    public List<Empleado> buscarPorNombre(String texto) {
        return empleadoRepository.findByNombreContaining(texto);
    }

    private static final double SUELDO_BASE = 50000.0;

    public double calcularSueldo(Empleado empleado) {
        return SUELDO_BASE + (5000.0 * empleado.getAnyos());
    }
}