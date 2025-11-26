package com.example.mysqlconnection.service;


import com.example.mysqlconnection.model.Paciente;
import com.example.mysqlconnection.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class PacienteService {


        @Autowired
        private PacienteRepository pacienteRepository;


        public List<Paciente> listAll() {
            return pacienteRepository.findAll();
        }


        public void save(Paciente paciente) {
            pacienteRepository.save(paciente);
        }

        public Paciente getById(Long id) {
            return pacienteRepository.findById(id).get();
        }


        public void delete(Long id) {
            pacienteRepository.deleteById(id);
        }

}
