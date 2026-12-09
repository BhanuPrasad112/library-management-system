package com.bp.librarymanagement.repository;

import com.bp.librarymanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRespository  extends JpaRepository<User,Long> {

    Optional<User> findByUsername(String username);

}
