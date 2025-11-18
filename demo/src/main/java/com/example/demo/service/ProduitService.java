package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Produit;
import com.example.demo.repository.ProduitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduitService {

    private final ProduitRepository produitRepository;

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    public List<Produit> findAll() {
        return produitRepository.findAll();
    }

    public Produit findById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit not found with id " + id));
    }

    public Produit save(Produit p) {
        return produitRepository.save(p);
    }

    public Produit update(Long id, Produit p) {
        Produit existing = findById(id);
        p.setId(existing.getId());
        return produitRepository.save(p);
    }

    public void delete(Long id) {
        Produit existing = findById(id);
        produitRepository.delete(existing);
    }
}
