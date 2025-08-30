package com.nirmata.NameAnalyzer.controller;


import com.nirmata.NameAnalyzer.dao.PersonRepository;
import com.nirmata.NameAnalyzer.model.Person;
import com.nirmata.NameAnalyzer.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/person")
@CrossOrigin(origins = "http://localhost:5173") // React frontend port (Vite)
public class PersonController {

    @Autowired
    private PersonRepository repository;

    @Autowired
    private PersonService service;

    @GetMapping("/all")
    public List<Person> getAll() {
        return repository.findAll();
    }

    @DeleteMapping("/export/name/{name}")
    public ResponseEntity<String> exportAndDeleteByName(@PathVariable String name) throws IOException {
        String filePath = service.exportAndDeleteByName(name);
        return ResponseEntity.ok("Exported & deleted. File saved at " + filePath);
    }

    @DeleteMapping("/export/maiden/{maidenName}")
    public ResponseEntity<String> exportAndDeleteByMaidenName(@PathVariable String maidenName) throws IOException {
        String filePath = service.exportAndDeleteByMaidenName(maidenName);
        return ResponseEntity.ok("Exported & deleted. File saved at " + filePath);
    }

    @DeleteMapping("/export/surname/{surname}")
    public ResponseEntity<String> exportAndDeleteBySurname(@PathVariable String surname) throws IOException {
        String filePath = service.exportAndDeleteBySurname(surname);
        return ResponseEntity.ok("Exported & deleted. File saved at " + filePath);
    }
}
