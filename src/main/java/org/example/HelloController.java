package org.example;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {

    // Для этого метода нужен UserRepository
    private final UserRepository userRepository;

    public HelloController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/addUser")
    public String addUser(
            @RequestParam("name") String name,
            @RequestParam("age") int age) {

        System.out.println("Получены данные: name=" + name + ", age=" + age);
        User newUser = new User(name, age);
        userRepository.save(newUser);
        return "Пользователь " + name + " успешно сохранен!";
    }
    @GetMapping("/users")
    public List<User> getAllUsers() {
        // Метод findAll() из UserRepository вернет список всех пользователей из базы
        return userRepository.findAll();
    }
    @GetMapping("/hello")
    public String sayHello() {
        return "Привет! Я написал свой первый бэкенд на Java!";
    }
    @GetMapping("/sum")
    public String sum() {
        int a = 5;
        int b = 10;
        return "Сумма чисел равна: " + (a + b);
    }
    // Удаление пользователя по ID
    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "Пользователь с ID " + id + " успешно удален!";
        } else {
            return "Пользователь с ID " + id + " не найден.";
        }
    }

}