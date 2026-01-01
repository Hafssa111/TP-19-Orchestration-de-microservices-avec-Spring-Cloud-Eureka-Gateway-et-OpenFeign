package com.example.serviceclient.controllers;

import com.example.serviceclient.entities.Client;
import com.example.serviceclient.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ClientController {
    @Autowired
    private ClientRepository clientRepository;

    @GetMapping("/clients")
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @GetMapping("/client/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return clientRepository.findById(id)
            .orElseThrow(() -> new Exception("Client non trouvé"));
    }
    
    @PostMapping("/clients")
    public Client save(@RequestBody Client client) {
        return clientRepository.save(client);
    }
    
    @DeleteMapping("/client/{id}")
    public void delete(@PathVariable Long id) {
        clientRepository.deleteById(id);
    }
}
