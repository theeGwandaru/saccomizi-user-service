package com.saccomizi.user.repository;

import com.saccomizi.user.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Integer> {

//    User save(User user);
//
//    @Override
//    Optional<User> findById(Integer id);
}
