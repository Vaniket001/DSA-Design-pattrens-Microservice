package com.avmd.movie.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.avmd.movie.entities.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

}
