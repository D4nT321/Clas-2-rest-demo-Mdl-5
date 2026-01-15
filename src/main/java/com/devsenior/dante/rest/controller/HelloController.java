package com.devsenior.dante.rest.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;




//Esto es un servicio REST 
@RestController
@RequestMapping("/api/hello")
public class HelloController {

    //Es para llamar al hola mundo
    @GetMapping
    public String sayHelloWorld() {

        return "Hello World!";

    }

    //GetMapping lo puedo llamar muchas veces, pero agrendo un /que lo diferencia
    @GetMapping("/name")
    public String sayHelloToMe(
        @RequestParam("nombre") String name, // @RequestParam(value = "nombre")
        @RequestParam(value = "apellido", required = false, defaultValue = "Demon") String lastName
        ) {
            //el unico que separa los parametros es ? y & 
            //value es para decir so es verdadero o falso
        return String.format("Hello %s  %s!", name, lastName);
    }

    @GetMapping("/name2/{name}") //Ruta
    public Map<String, Object> sayHelloToMe2(@PathVariable("name")String name) {

        //return String.format("Hello %s again!", name);
        //es decir var nos devuelve un string
        var value = String.format("Hello %s again!", name);
        return Map.of("nombre", value, "edad", 33, "activo", true);

    }

    @PostMapping
    public String postMethodName(@RequestBody String entity) {
        return "Creando la entidad: " + entity;
    }

    @PutMapping
    public String putMethodName(@RequestBody String entity) {
        return "Actualizando la entidad: " + entity;
    
    }

    
    @DeleteMapping("/{id}")
    public String deleteMethodNme(@PathVariable String id) {
        return "Eliminando el id: " + id; 

    }
    
}
