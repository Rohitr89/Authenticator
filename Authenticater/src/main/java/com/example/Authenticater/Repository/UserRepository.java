package com.example.Authenticater.Repository;

import com.example.Authenticater.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {

    Optional<User> findByEmailId(String emailId);

    User findById(int id);
}
