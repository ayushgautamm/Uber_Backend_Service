package com.example.Product.Service.services;

import com.example.Product.Service.models.Review;
import com.example.Product.Service.repository.ReviewRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    @Override
    public Optional<Review> findReviewById(Long id) {
        return reviewRepository.findById(id);
    }

    @Override
    public List<Review> findAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public boolean deleteReviewById(Long id) {
        try {
            Review review = reviewRepository.findById(id)
                    .orElseThrow(EntityNotFoundException::new);

            reviewRepository.delete(review);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Review publishReview(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    public Review updateReview(Long id, Review newReviewData) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        if (newReviewData.getRating() != null) {
            review.setRating(newReviewData.getRating());
        }

        if (newReviewData.getContent() != null) {
            review.setContent(newReviewData.getContent());
        }

        return reviewRepository.save(review);
    }
}
