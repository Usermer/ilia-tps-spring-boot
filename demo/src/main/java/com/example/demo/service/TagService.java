package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Tag;
import com.example.demo.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<Tag> findAll() {
        return tagRepository.findAll();
    }

    public Tag findById(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found with id " + id));
    }

    public Tag save(Tag t) {
        return tagRepository.save(t);
    }

    public Tag update(Long id, Tag t) {
        Tag existing = findById(id);
        t.setId(existing.getId());
        return tagRepository.save(t);
    }

    public void delete(Long id) {
        Tag existing = findById(id);
        tagRepository.delete(existing);
    }
}
