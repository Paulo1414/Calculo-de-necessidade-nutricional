package com.example.mysqlconnection.repository;

import com.example.mysqlconnection.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PacienteRepository extends JpaRepository<Paciente, Long> {


    Long id(Long id);
}
