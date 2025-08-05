package com.example.JobSentinel.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository  extends JpaRepository<User, Long> {

    // so I use the Optional class because exists the moments when the user by a certain username doesn't exist
    Optional<User> findByUsername(String username);
}
