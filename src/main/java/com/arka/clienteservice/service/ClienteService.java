package com.arka.clienteservice.service;

import com.arka.clienteservice.model.Cliente;
import com.arka.clienteservice.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    public Mono<Cliente> registrar(Cliente cliente) {
        return repository.save(cliente);
    }

    public Flux<Cliente> listar() {
        return repository.findAll();
    }

    public Mono<Cliente> obtenerPorId(String id) {
        return repository.findById(id);
    }

    public Mono<Cliente> actualizar(String id, Cliente cliente) {
        return repository.findById(id)
                .flatMap(c -> {
                    c.setNombre(cliente.getNombre());
                    c.setDireccion(cliente.getDireccion());
                    c.setCorreo(cliente.getCorreo());
                    c.setTelefono(cliente.getTelefono());
                    c.setDocumento(cliente.getDocumento());
                    return repository.save(c);
                });
    }

    public Mono<Void> eliminar(String id) {
        return repository.deleteById(id);
    }
}