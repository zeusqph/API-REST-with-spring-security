package com.example.testSpringSecurity.ModelEntity;


import jakarta.persistence.*;
@Table(name = "persona")
@Entity
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Basic

    String ubication;
    @Column(name = "full_name")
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUbication() {
        return ubication;
    }

    public void setUbication(String ubication) {
        this.ubication = ubication;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
