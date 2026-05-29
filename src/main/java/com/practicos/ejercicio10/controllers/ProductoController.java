package com.practicos.ejercicio10.controllers;

import com.practicos.ejercicio10.models.Producto;
import com.practicos.ejercicio10.repositories.ProductoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository){
        this.productoRepository = productoRepository;
    }

    @PostMapping
    public ResponseEntity<Producto> agregar (@RequestBody Producto producto){
        Producto p = productoRepository.save(producto);
        return ResponseEntity.ok(p);
    }

    @GetMapping
    public ResponseEntity<List<Producto>> obtenerTodos(){
        return ResponseEntity.ok(productoRepository.findAll());
    }
}
