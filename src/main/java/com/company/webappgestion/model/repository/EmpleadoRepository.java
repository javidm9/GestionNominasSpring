package com.company.webappgestion.model.repository;

import com.company.webappgestion.model.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, String> {

    List<Empleado> findByNombreContaining(String texto);
    }

