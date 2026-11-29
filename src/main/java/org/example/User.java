package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.*;

@Entity(name = "users") // Говорит Spring: "Этот класс — таблица в базе данных"
public class User {

    @Id // Это первичный ключ (уникальный ID)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // База сама будет назначать ID
    private Long id;

    private String name;
    private int age;

    // Пустой конструктор обязателен для Hibernate (JPA)
    public User() {
    }

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    // Связь "Один ко многим": у одного пользователя может быть много постов
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Post> posts = new ArrayList<>();

    // Геттеры и сеттеры (нужны, чтобы Spring мог читать и записывать данные)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}