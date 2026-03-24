
package com.baozi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.baozi.model.Produto;
import com.baozi.repository.ProdutoRepository;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @PostMapping
    public Produto create(@RequestBody Produto obj) {
        return repository.save(obj);
    }

    @GetMapping
    public List<Produto> list() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Produto get(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
