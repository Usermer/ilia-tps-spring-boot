package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Categorie;
import com.example.demo.repository.CategorieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService {

    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public List<Categorie> findAll() {
        return categorieRepository.findAll();
    }

    public Categorie findById(Long id) {
        return categorieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categorie not found with id " + id));
    }

    public Categorie save(Categorie c) {
        return categorieRepository.save(c);
    }

    public Categorie update(Long id, Categorie c) {
        Categorie existing = findById(id);
        c.setId(existing.getId());
        return categorieRepository.save(c);
    }

    public void delete(Long id) {
        Categorie existing = findById(id);
        categorieRepository.delete(existing);
    }
}
