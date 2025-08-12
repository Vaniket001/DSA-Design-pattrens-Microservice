package com.lcwd.rating.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lcwd.rating.entities.Rating;
import com.lcwd.rating.exceptions.ResourceNotFoundException;
import com.lcwd.rating.repositories.RatingRepository;
import com.lcwd.rating.services.RatingService;

@Service
public class RatingServiceImpl implements RatingService {

	@Autowired
	private RatingRepository ratingRepository;

	public Rating createRating(Rating rating) {

		String ratingId = UUID.randomUUID().toString();
		rating.setRatingId(ratingId);

		return ratingRepository.save(rating);
	}

	public List<Rating> getAllRatings() {
		return ratingRepository.findAll();
	}

	public List<Rating> getRatingsByUserId(String userId) {

		List<Rating> ratings = ratingRepository.findByUserId(userId);
		if (ratings.isEmpty()) {
			throw new ResourceNotFoundException("Rating of this userId " + userId + ", is not found!!");
		}
		return ratings;
	}

	public List<Rating> getRatingsByHotelId(String hotelId) {

		List<Rating> ratings = ratingRepository.findByHotelId(hotelId);
		if (ratings.isEmpty()) {
			throw new ResourceNotFoundException("Rating of this hotelId " + hotelId + ", is not found!!");
		}
		return ratings;
	}

}
