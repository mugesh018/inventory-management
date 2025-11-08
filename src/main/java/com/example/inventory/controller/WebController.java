package com.example.inventory.controller;

import com.example.inventory.repository.ItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WebController {
    private final ItemRepository repo;
    public WebController(ItemRepository repo) { this.repo = repo; }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("items", repo.findAll());
        return "index";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        var it = repo.findById(id);
        if (it.isEmpty()) return "redirect:/";
        model.addAttribute("item", it.get());
        return "edit";
    }
}
