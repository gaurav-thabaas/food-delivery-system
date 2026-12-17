package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.ReviewRequestDto;
import com.gaurav.food_delivery_system.dto.responce.ReviewResponceDto;
import com.gaurav.food_delivery_system.entity.Restaurant;
import com.gaurav.food_delivery_system.entity.Review;
import com.gaurav.food_delivery_system.entity.User;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.RestaurantRepository;
import com.gaurav.food_delivery_system.repository.ReviewRepository;
import com.gaurav.food_delivery_system.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final RestaurantRepository restaurantRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            UserRepository userRepository,
            RestaurantRepository restaurantRepository
    ) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.restaurantRepository = restaurantRepository;
    }


    // ================= CREATE REVIEW =================

    @Transactional
    public ReviewResponceDto createReview(
            Long userId,
            Long restaurantId,
            ReviewRequestDto request
    ) {

        User user = userRepository
                .findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        Restaurant restaurant = restaurantRepository
                .findByIdAndIsDeletedFalse(restaurantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Restaurant not found"
                        )
                );

        if (request.getRating() == null ||
                request.getRating() < 1 ||
                request.getRating() > 5) {

            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5"
            );
        }

        Review review = new Review();

        review.setRating(request.getRating().intValue());
        review.setComment(request.getComment());
        review.setUser(user);
        review.setRestaurant(restaurant);

        Review savedReview =
                reviewRepository.save(review);

        return mapToResponse(savedReview);
    }


    // ================= GET REVIEW BY ID =================

    public ReviewResponceDto getReviewById(Long id) {

        Review review = reviewRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Review not found"
                        )
                );

        return mapToResponse(review);
    }


    // ================= GET RESTAURANT REVIEWS =================

    public List<ReviewResponceDto> getRestaurantReviews(
            Long restaurantId
    ) {

        restaurantRepository
                .findByIdAndIsDeletedFalse(restaurantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Restaurant not found"
                        )
                );

        return reviewRepository
                .findByRestaurantIdAndIsDeletedFalse(restaurantId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // ================= GET USER REVIEWS =================

    public List<ReviewResponceDto> getUserReviews(
            Long userId
    ) {

        userRepository
                .findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        return reviewRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // ================= UPDATE REVIEW =================

    @Transactional
    public ReviewResponceDto updateReview(
            Long id,
            ReviewRequestDto request
    ) {

        Review review = reviewRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Review not found"
                        )
                );

        if (request.getRating() == null ||
                request.getRating() < 1 ||
                request.getRating() > 5) {

            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5"
            );
        }

        review.setRating(
                request.getRating().intValue()
        );

        review.setComment(
                request.getComment()
        );

        Review updatedReview =
                reviewRepository.save(review);

        return mapToResponse(updatedReview);
    }


    // ================= DELETE REVIEW =================

    @Transactional
    public void deleteReview(Long id) {

        Review review = reviewRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Review not found"
                        )
                );

        review.setIsDeleted(true);

        reviewRepository.save(review);
    }


    // ================= MAPPER =================

    private ReviewResponceDto mapToResponse(
            Review review
    ) {

        ReviewResponceDto response =
                new ReviewResponceDto();

        response.setId(review.getId());

        response.setRating(
                review.getRating().doubleValue()
        );

        response.setComment(
                review.getComment()
        );

        response.setUserName(
                review.getUser().getName()
        );

        response.setCreatedAt(
                review.getCreatedAt()
        );

        return response;
    }
}