package com.example.testSpringSecurity.Service;

import com.example.testSpringSecurity.ModelEntity.Persona;
import com.example.testSpringSecurity.Repository.PersonaRepository;
import org.aspectj.weaver.patterns.PerObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository){
        this.personaRepository = personaRepository;
    }

    public List<Persona> listarPersonas(){
        return personaRepository.findAll();
    }

    public Persona crearPersona(Persona persona){
        return personaRepository.save(persona);
    }

    public Persona modificarPersona(Long id , Persona persona){
        persona.setId(id);
        return personaRepository.save(persona);
    }

    public void eliminarPersona(Long id){
        personaRepository.deleteById(id);
    }

    public Persona buscarPersonaPorId(Long id){
        return personaRepository.findById(id).orElse(null);
    }
}
