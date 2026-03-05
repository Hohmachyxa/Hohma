package com.example.untitled.repository;
import com.example.untitled.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>{
    void findAllByMail(String mail);

    void findAllByLogin(String login);

    boolean existsByLogin(String login);
}
