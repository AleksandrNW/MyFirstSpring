package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

@SpringBootTest
@Transactional
class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveUser() {
        User testUser = new User("TestName", 30);
        User savedUser = userRepository.save(testUser);

        assertNotNull(savedUser.getId());
        assertEquals("TestName", savedUser.getName());
        assertEquals(30, savedUser.getAge());
    }

    @Test
    void testFindAllUsers() {
        // 1. Создаём и сохраняем двух разных пользователей
        User user1 = new User("Alice", 20);
        User user2 = new User("Bob", 25);
        userRepository.save(user1);
        userRepository.save(user2);

        // 2. Получаем список всех пользователей
        List<User> users = userRepository.findAll();

        // 3. Проверяем, что в списке ровно 2 пользователя
        assertEquals(2, users.size());
    }
}
