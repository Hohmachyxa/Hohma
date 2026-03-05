package com.example.untitled.service;
import com.example.untitled.model.User;
import com.example.untitled.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @PostConstruct
    public void run(){
        User user1 = new User("Daniil", "testa@mail.com");
        User user2 = new User("D@nila", "testy@mail.com");
        User user3 = new User("D@n1lloid", "teste@mail.com");
        User user4 = new User("Toid", "Svetoid@mail.com");
        User user5 = new User("Dil", "Hohma@mail.com");

        createUser(user1);
        createUser(user2);
        createUser(user3);
        createUser(user4);
        createUser(user5);

        getUserByEmail("testa@mail.com");
        getByNameConsist("Dan");
        getByName("Danila");
        getUserById(3L);
        deleteUser(3L);
        updateUser(1L, "Burger", "brug@mail.com");
    }

    public void createUser(User user) {
        userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public void getUserById(Long id) {
        userRepository.findById(id);
    }

    public void getUserByEmail(String mail) {
        userRepository.findAllByMail(mail);
    }

    public void getByNameConsist(String login){
        userRepository.findAllByLogin(login);
    }

    public void getByName(String login){
        boolean exists = userRepository.existsByLogin(login);
        if(!exists){
            System.out.println("Таких нету");
        }
        else{
            System.out.println("Есть");
        }
    }

    public void updateUser(Long id, String login, String mail) {
        Optional<User> user = userRepository.findById(id);
        user.get().setLogin(login);
        user.get().setMail(mail);
        userRepository.save(user.get());
    }
}