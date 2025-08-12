package com.avmd.movie.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.avmd.movie.entities.Movie;
import com.avmd.movie.repositories.MovieRepository;
import com.avmd.movie.services.MovieService;

@Service
public class MovieServiceImpl implements MovieService {
	
	@Autowired
    private MovieRepository movieRepository;

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

}
