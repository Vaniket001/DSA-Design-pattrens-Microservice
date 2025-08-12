package com.avmd.movie.services;

import java.util.List;

import com.avmd.movie.entities.Movie;

public interface MovieService {

	public List<Movie> getAllMovies();

	public Movie getMovieById(Long id);

	public Movie addMovie(Movie movie);
}
