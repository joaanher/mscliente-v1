package com.arka.clienteservice.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    @Id
    private String idCliente;

    private String nombre;
    private String direccion;
    private String correo;
    private String telefono;
    private String documento;
}