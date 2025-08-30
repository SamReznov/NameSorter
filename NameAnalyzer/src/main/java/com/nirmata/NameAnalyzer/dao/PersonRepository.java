package com.nirmata.NameAnalyzer.dao;


import com.nirmata.NameAnalyzer.model.Person;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByName(String name);
    List<Person> findBySurname(String surname);
    List<Person> findByMaidenName(String maidenName);


    @Modifying
    @Transactional
    void deleteByName(String name);

    @Modifying
    @Transactional
    void deleteBySurname(String surname);

    @Modifying
    @Transactional
    void deleteByMaidenName(String maidenName);
}
