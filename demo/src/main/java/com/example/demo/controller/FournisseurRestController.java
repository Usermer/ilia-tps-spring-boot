package com.example.demo.controller;

import com.example.demo.model.Fournisseur;
import com.example.demo.service.FournisseurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/fournisseurs")
public class FournisseurRestController {

    private final FournisseurService fournisseurService;

    public FournisseurRestController(FournisseurService fournisseurService) {
        this.fournisseurService = fournisseurService;
    }

    @GetMapping
    public List<Fournisseur> all() {
        return fournisseurService.findAll();
    }

    @GetMapping("/{id}")
    public Fournisseur get(@PathVariable Long id) {
        return fournisseurService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Fournisseur> create(@RequestBody Fournisseur f) {
        Fournisseur saved = fournisseurService.save(f);
        return ResponseEntity.created(URI.create("/api/fournisseurs/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public Fournisseur update(@PathVariable Long id, @RequestBody Fournisseur f) {
        return fournisseurService.update(id, f);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        fournisseurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
