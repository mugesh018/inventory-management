package com.example.inventory.controller;

import com.example.inventory.model.Item;
import com.example.inventory.repository.ItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/items")
public class ApiController {
    private final ItemRepository repo;

    public ApiController(ItemRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Item> list() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Item item) {
        if (item.getName() == null || item.getName().isBlank()) {
            return ResponseEntity.badRequest().body("name is required");
        }
        if (item.getProductCode() == null || item.getProductCode().isBlank()) {
            return ResponseEntity.badRequest().body("productCode is required");
        }
        if (repo.findByProductCode(item.getProductCode()).isPresent()) {
            return ResponseEntity.badRequest().body("productCode already exists");
        }
        Item saved = repo.save(item);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Item data) {
        Optional<Item> o = repo.findById(id);
        if (o.isEmpty()) return ResponseEntity.notFound().build();
        Item item = o.get();
        if (data.getProductCode() != null && !data.getProductCode().equals(item.getProductCode())) {
            if (repo.findByProductCode(data.getProductCode()).isPresent()) return ResponseEntity.badRequest().body("productCode already exists");
            item.setProductCode(data.getProductCode());
        }
        if (data.getName() != null) item.setName(data.getName());
        if (data.getCategory() != null) item.setCategory(data.getCategory());
        if (data.getQuantity() != null) item.setQuantity(data.getQuantity());
        if (data.getSupplier() != null) item.setSupplier(data.getSupplier());
        if (data.getPrice() != null) item.setPrice(data.getPrice());
        if (data.getLocation() != null) item.setLocation(data.getLocation());
        Item saved = repo.save(item);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Optional<Item> o = repo.findById(id);
        if (o.isEmpty()) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.ok().body("deleted");
    }
}
