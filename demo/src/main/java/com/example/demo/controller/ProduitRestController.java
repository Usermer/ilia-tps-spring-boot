package com.example.demo.controller;

import com.example.demo.model.Produit;
import com.example.demo.service.ProduitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitRestController {

    private final ProduitService produitService;

    public ProduitRestController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public List<Produit> all() {
        return produitService.findAll();
    }

    @GetMapping("/{id}")
    public Produit get(@PathVariable Long id) {
        return produitService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Produit> create(@RequestBody Produit p) {
        Produit saved = produitService.save(p);
        return ResponseEntity.created(URI.create("/api/produits/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public Produit update(@PathVariable Long id, @RequestBody Produit p) {
        return produitService.update(id, p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        produitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
