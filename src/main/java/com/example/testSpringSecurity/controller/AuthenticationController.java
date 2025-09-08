package com.example.testSpringSecurity.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class AuthenticationController {

    @RequestMapping("/usuario")
    public String usuario(){
        return "Hola Buenas tardes, eres un usuario";
    }

    @RequestMapping("/admin")
    public  String admin(){
        return  "Hola Buenas tardes , eres un administrador";
    }
}
