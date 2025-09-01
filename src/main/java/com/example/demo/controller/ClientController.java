package com.example.demo.controller;
import java.util.List;
import com.example.demo.model.Client;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.repo.ClientRepository;



 @RestController
@RequestMapping("/api/clients")

public class ClientController {
    
    private final ClientRepository repo;

    public ClientController(ClientRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Client> getAllClients() {
        return repo.findAll();
    }
     //add a client
    @PostMapping
    public Client addClient(@RequestBody Client client) {
        return repo.save(client);
    }
}



