package com.arka.clienteservice.controller;

import com.arka.clienteservice.model.Cliente;
import com.arka.clienteservice.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;

    @PostMapping
    public Mono<Cliente> registrar(@RequestBody Cliente cliente) {
        return service.registrar(cliente);
    }

    @GetMapping
    public Flux<Cliente> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Mono<Cliente> obtenerPorId(@PathVariable String id) {
        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Mono<Cliente> actualizar(@PathVariable String id, @RequestBody Cliente cliente) {
        return service.actualizar(id, cliente);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> eliminar(@PathVariable String id) {
        return service.eliminar(id);
    }
}

