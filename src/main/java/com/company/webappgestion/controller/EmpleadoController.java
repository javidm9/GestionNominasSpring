package com.company.webappgestion.controller;


import com.company.webappgestion.model.entity.Empleado;

import com.company.webappgestion.model.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/empresa")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;


    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/listar")
    public String listarEmpleados(Model model) {
        model.addAttribute("listaDeEmpleados", empleadoService.findAll());
        return "listarEmpleados";
    }
    @GetMapping("/buscarSalario")
    public String mostrarFormularioSalario() {
        return "buscarSalario";
    }

    @GetMapping("/calcularSalario")
    public String calcularSalario(@RequestParam("dni") String dni, Model model) {
        Optional<Empleado> opt = empleadoService.findByDni(dni);

        if (opt.isPresent()) {
            double sueldo = empleadoService.calcularSueldo(opt.get());
            model.addAttribute("dniConsultado", dni);
            model.addAttribute("salarioCalculado", sueldo);
            return "mostrarSalario";
        } else {
            model.addAttribute("error", "Empleado no encontrado con DNI: " + dni);
            return "error";
        }
    }

    @GetMapping("/buscarEmpleado")
    public String mostrarFormularioBusqueda() {
        return "buscarEmpleado";
    }

    @GetMapping("/buscarEmpleados")
    public String buscarEmpleados(@RequestParam("filtro") String filtro, Model model) {
        List<Empleado> encontrados = empleadoService.buscarPorNombre(filtro);
        model.addAttribute("listaResultados", encontrados);
        return "resultadoBusqueda";
    }

    @GetMapping("/modificarEmpleado")
    public String mostrarFormularioModificar(@RequestParam("dni") String dni, Model model) {
        Optional<Empleado> opt = empleadoService.findByDni(dni);
        if (opt.isPresent()) {
            model.addAttribute("empleadoAEditar", opt.get());
            return "modificarEmpleado";
        } else {
            model.addAttribute("error", "No se pudo encontrar el empleado para modificar.");
            return "error";
        }
    }

    @PostMapping("/guardarCambios")
    public String guardarCambios(@ModelAttribute Empleado empleado) {
        empleadoService.guardarEmpleado(empleado);
        return "redirect:/empresa/listar";
    }
}