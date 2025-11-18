package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Fournisseur;
import com.example.demo.repository.FournisseurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FournisseurService {

    private final FournisseurRepository fournisseurRepository;

    public FournisseurService(FournisseurRepository fournisseurRepository) {
        this.fournisseurRepository = fournisseurRepository;
    }

    public List<Fournisseur> findAll() {
        return fournisseurRepository.findAll();
    }

    public Fournisseur findById(Long id) {
        return fournisseurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fournisseur not found with id " + id));
    }

    public Fournisseur save(Fournisseur f) {
        return fournisseurRepository.save(f);
    }

    public Fournisseur update(Long id, Fournisseur f) {
        Fournisseur existing = findById(id);
        f.setId(existing.getId());
        return fournisseurRepository.save(f);
    }

    public void delete(Long id) {
        Fournisseur existing = findById(id);
        fournisseurRepository.delete(existing);
    }
}
