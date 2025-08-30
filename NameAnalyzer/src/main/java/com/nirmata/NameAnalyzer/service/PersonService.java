package com.nirmata.NameAnalyzer.service;

import com.nirmata.NameAnalyzer.dao.PersonRepository;
import com.nirmata.NameAnalyzer.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Service
public class PersonService {

    @Autowired
    private PersonRepository repository;

    @Value("${file.export.path}")   // reads from application.properties
    private String exportPath;

    public String exportAndDeleteByName(String name) throws IOException {
        List<Person> people = repository.findByName(name);
        String filePath = writeToFile(people, "name.txt");
        repository.deleteByName(name);
        return filePath;
    }

    public String exportAndDeleteByMaidenName(String maidenName) throws IOException {
        List<Person> people = repository.findByMaidenName(maidenName);
        String filePath = writeToFile(people, "midname.txt");
        repository.deleteByMaidenName(maidenName);
        return filePath;
    }

    public String exportAndDeleteBySurname(String surname) throws IOException {
        List<Person> people = repository.findBySurname(surname);
        String filePath = writeToFile(people, "surname.txt");
        repository.deleteBySurname(surname);
        return filePath;
    }

    private String writeToFile(List<Person> people, String fileName) throws IOException {
        // Ensure directory exists
        Path dirPath = Paths.get(exportPath);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }

        Path filePath = dirPath.resolve(fileName);  // save inside configured folder
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            for (Person p : people) {
                writer.write(p.getId() + "," + p.getName() + "," + p.getSurname() + "," + p.getMaidenName());
                writer.newLine();
            }
        }
        return filePath.toAbsolutePath().toString();
    }
}
