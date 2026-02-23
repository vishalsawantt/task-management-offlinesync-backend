package com.task.management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.task.management.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {
	Optional<Users> findByUsername(String username);
}
