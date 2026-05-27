package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Componente;
import com.example.demo.service.ComponenteService;

@RestController
@RequestMapping("componentes")
@CrossOrigin(origins = "*", methods = {
        RequestMethod.GET,
        RequestMethod.POST,
        RequestMethod.DELETE,
        RequestMethod.PUT
})
public class ComponenteController {

    @Autowired
    private ComponenteService service;

    @GetMapping
    public List<Componente> getAll() {
        return service.getAll();
    }
}

