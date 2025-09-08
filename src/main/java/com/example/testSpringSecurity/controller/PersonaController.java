package com.example.testSpringSecurity.controller;

import com.example.testSpringSecurity.ModelEntity.Persona;
import com.example.testSpringSecurity.Service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonaController {

    @Autowired
    PersonaService personaService;

    @GetMapping("/persona")
    public List<Persona>listarPersonas(){
        return  personaService.listarPersonas();
    }

    @PostMapping("/persona")
    public  Persona crearPersona(@RequestBody Persona persona){
        return personaService.crearPersona(persona);
    }

    @PutMapping("/persona/{id}")
    public Persona modificarPersona(@PathVariable Long id,@RequestBody Persona persona){
        persona.setId(id);
        return personaService.modificarPersona(id,persona);
    }


    @DeleteMapping("/persona/{id}")
    public void eliminarPersona(@PathVariable Long id){
        personaService.eliminarPersona(id);
    }


    @GetMapping("/persona/{id}")
    public Persona buscarPersonaPorId(@PathVariable Long id){
        return personaService.buscarPersonaPorId(id);
    }

}
