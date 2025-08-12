package com.avmd.movie.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.avmd.movie.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
