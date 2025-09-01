package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.demo.model.Client;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.repo.ClientRepository;

@Controller

public class ViewController {

     private final ClientRepository repo;

    public ViewController(ClientRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/clientsView") //display client list
    public String showClients(Model model) {
        model.addAttribute("clients", repo.findAll());
        return "clients"; // maps to templates/clients.html
    }
    //show clients and form
    @GetMapping("/clients")
public String showClientsAndForm(Model model) {
    model.addAttribute("client", new Client());     // empty object for the form
    model.addAttribute("clients", repo.findAll());  // list of existing clients
    return "clients"; // one template with both
}
// Save new or updated client
    @PostMapping("/clients")
    public String saveClient(@ModelAttribute("client") Client client) {
        repo.save(client); // if id is null -> insert, if id exists -> update
        return "redirect:/clients";
    }

    // Load a client into the form for editing
    @GetMapping("/clients/edit/{id}")
    public String editClient(@PathVariable Long id, Model model) {
        Client existingClient = repo.findById(id).orElseThrow();
        model.addAttribute("client", existingClient); // prefill form
        model.addAttribute("clients", repo.findAll()); // keep list
        return "clients"; // reuse same page
    }

    // Delete client
    @GetMapping("/clients/delete/{id}")
    public String deleteClient(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/clients";
    }

}
