package com.ecommerce.controller;

import com.ecommerce.model.Carrito;
import com.ecommerce.repository.CarritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/carrito")
public class CarritoController {

    @Autowired
    private CarritoRepository repo;

    @PostMapping
    public Carrito crear(@RequestBody Carrito c) {
        return repo.save(c);
    }

    @GetMapping("/{id}")
    public Carrito obtener(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }
}