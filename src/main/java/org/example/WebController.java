package org.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // Внимание: здесь @Controller, а не @RestController!
public class WebController {

    private final UserRepository userRepository;

    public WebController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Показывает страницу с формой (GET запрос)
    @GetMapping("/web")
    public String showForm() {
        return "index"; // Это имя файла из папки templates (index.html)
    }

    // Обрабатывает нажатие кнопки "Сохранить" (POST запрос)
    @PostMapping("/addUserForm")
    public String addUserForm(@RequestParam("name") String name,
                              @RequestParam("age") int age,
                              Model model) {
        // Сохраняем в базу
        User newUser = new User(name, age);
        userRepository.save(newUser);

        // Передаем сообщение на страницу, чтобы пользователь увидел успех
        model.addAttribute("message", "Пользователь " + name + " успешно добавлен!");

        return "index"; // Возвращаемся на ту же страницу
    }
}