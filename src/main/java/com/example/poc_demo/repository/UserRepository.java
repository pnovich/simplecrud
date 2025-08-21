package com.example.poc_demo.repository;

import com.example.poc_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUid(String uid);
    Optional<User> findByName(String name);
    boolean existsByUid(String uid);
    boolean existsByName(String name);
}
