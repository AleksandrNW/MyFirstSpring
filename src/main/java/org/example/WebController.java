package org.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // Внимание: здесь @Controller, а не @RestController!
public class WebController {

    private final UserRepository userRepository;

    public WebController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Показывает страницу с формой (GET запрос)
    @GetMapping("/web")
    public String showForm(@RequestParam(value = "page", defaultValue = "0") int page, Model model) {
        // Создаем объект Pageable (0 - номер страницы, 5 - количество пользователей на странице)
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page, 5);

        // Получаем страницу с пользователями из базы
        org.springframework.data.domain.Page<User> userPage = userRepository.findAll(pageable);

        // Передаем на страницу список пользователей и информацию о страницах
        model.addAttribute("users", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());

        return "index";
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
    @PostMapping("/deleteUser")
    public String deleteUser(@RequestParam("id") Long id) {
        userRepository.deleteById(id);
        return "redirect:/web";
    }
}