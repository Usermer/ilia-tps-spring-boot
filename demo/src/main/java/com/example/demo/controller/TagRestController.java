package com.example.demo.controller;

import com.example.demo.model.Tag;
import com.example.demo.service.TagService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagRestController {

    private final TagService tagService;

    public TagRestController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public List<Tag> all() {
        return tagService.findAll();
    }

    @GetMapping("/{id}")
    public Tag get(@PathVariable Long id) {
        return tagService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Tag> create(@RequestBody Tag t) {
        Tag saved = tagService.save(t);
        return ResponseEntity.created(URI.create("/api/tags/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public Tag update(@PathVariable Long id, @RequestBody Tag t) {
        return tagService.update(id, t);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tagService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
