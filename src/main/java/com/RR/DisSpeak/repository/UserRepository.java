package com.RR.DisSpeak.repository;

import com.RR.DisSpeak.model.entity.User;
import com.RR.DisSpeak.model.entity.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByStatus(Status status);

    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

}
