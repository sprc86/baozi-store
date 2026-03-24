
package com.baozi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.baozi.model.Pedido;
import com.baozi.repository.PedidoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @PostMapping
    public Pedido create(@RequestBody Pedido obj) {
        return repository.save(obj);
    }

    @GetMapping
    public List<Pedido> list() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Pedido get(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
