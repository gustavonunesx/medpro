package com.medpro.medpro.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.medpro.medpro.model.dto.Paciente;

@RestController 
@RequestMapping ("paciente")
public class PacienteController {
     @PostMapping 
    public void cadastrar(@RequestBody Paciente dados){
        System.out.println(dados);
    
    }
}
