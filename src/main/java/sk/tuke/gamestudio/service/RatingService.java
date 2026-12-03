package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Rating;

public interface RatingService {
    void addRating(Rating rating);

    double getAverageRating(String game);
}
