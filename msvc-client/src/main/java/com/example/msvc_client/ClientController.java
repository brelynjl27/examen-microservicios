package com.example.msvc_client;

import com.example.msvc_client.Client;
import com.example.msvc_client.ClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @GetMapping("/clients")
    public List<Client> listarClientes() {
        return service.listarClientes();
    }
}