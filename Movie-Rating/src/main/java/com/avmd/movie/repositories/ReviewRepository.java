package com.avmd.movie.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.avmd.movie.entities.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

}
