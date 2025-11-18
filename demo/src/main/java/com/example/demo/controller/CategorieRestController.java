package com.example.demo.controller;

import com.example.demo.model.Categorie;
import com.example.demo.service.CategorieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategorieRestController {

    private final CategorieService categorieService;

    public CategorieRestController(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @GetMapping
    public List<Categorie> all() {
        return categorieService.findAll();
    }

    @GetMapping("/{id}")
    public Categorie get(@PathVariable Long id) {
        return categorieService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Categorie> create(@RequestBody Categorie c) {
        Categorie saved = categorieService.save(c);
        return ResponseEntity.created(URI.create("/api/categories/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public Categorie update(@PathVariable Long id, @RequestBody Categorie c) {
        return categorieService.update(id, c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categorieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
