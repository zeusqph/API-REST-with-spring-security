package com.example.testSpringSecurity.ModelEntity;


import jakarta.persistence.*;

@Entity
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Basic

    String ubication;
    String fullname;
    String image;
    String position;

    public Persona(Long id,String ubication,String fullname,String image,String position) {
        this.id=id;
        this.ubication=ubication;
        this.fullname=fullname;
        this.position=position;
        this.image=image;
    }

    public Persona() {
    }
}
