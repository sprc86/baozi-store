
package com.baozi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.baozi.model.Cliente;
import com.baozi.repository.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    @PostMapping
    public Cliente create(@RequestBody Cliente obj) {
        return repository.save(obj);
    }

    @GetMapping
    public List<Cliente> list() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Cliente get(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
