package com.springboot.demo.repository;

import com.springboot.demo.model.Console;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConsoleRepository extends JpaRepository<Console, Long> {


    Optional<Console> findByName(String name);
}