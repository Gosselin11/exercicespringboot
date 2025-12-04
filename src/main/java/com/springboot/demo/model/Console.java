package com.springboot.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "console")
public class Console {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String manufacturer;

    @Column(name = "publish_at")
    private String publishAt;


    public Console() {
    }


    public Console(Long id, String name, String manufacturer, String publishAt) {
        this.id = id;
        this.name = name;
        this.manufacturer = manufacturer;
        this.publishAt = publishAt;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public String getPublishAt() { return publishAt; }
    public void setPublishAt(String publishAt) { this.publishAt = publishAt; }

    @Override
    public String toString() {
        return "Console{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", publishAt='" + publishAt + '\'' +
                '}';
    }
}