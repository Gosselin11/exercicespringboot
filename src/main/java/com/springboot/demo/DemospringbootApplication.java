package com.springboot.demo;

import com.springboot.demo.model.Console;
import com.springboot.demo.repository.ConsoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemospringbootApplication implements CommandLineRunner {

    @Autowired
    private ConsoleRepository consoleRepository;

    public static void main(String[] args) {
        SpringApplication.run(DemospringbootApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {


        Console ps5 = new Console(null, "PlayStation 5", "Sony", "2020");
        Console xbox = new Console(null, "Xbox Series X", "Microsoft", "2020");
        Console switchN = new Console(null, "Nintendo Switch", "Nintendo", "2017");


        consoleRepository.save(ps5);
        consoleRepository.save(xbox);
        consoleRepository.save(switchN);


        System.out.println("\n--- Liste des consoles ---");
        consoleRepository.findAll().forEach(System.out::println);


        System.out.println("\n--- Console ID 1 ---");
        System.out.println(consoleRepository.findById(1L).orElse(null));


        System.out.println("\n--- Console par nom 'PlayStation 5' ---");
        System.out.println(consoleRepository.findByName("PlayStation 5").orElse(null));
    }
}