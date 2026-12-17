package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.ReviewRequestDto;
import com.gaurav.food_delivery_system.dto.responce.ReviewResponceDto;
import com.gaurav.food_delivery_system.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(
            ReviewService reviewService
    ) {
        this.reviewService = reviewService;
    }


    // CREATE REVIEW
    @PostMapping("/user/{userId}/restaurant/{restaurantId}")
    public ResponseEntity<ReviewResponceDto> createReview(
            @PathVariable Long userId,
            @PathVariable Long restaurantId,
            @Valid @RequestBody ReviewRequestDto request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        reviewService.createReview(
                                userId,
                                restaurantId,
                                request
                        )
                );
    }


    // GET REVIEW BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponceDto> getReviewById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                reviewService.getReviewById(id)
        );
    }


    // GET RESTAURANT REVIEWS
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<ReviewResponceDto>>
    getRestaurantReviews(
            @PathVariable Long restaurantId
    ) {

        return ResponseEntity.ok(
                reviewService.getRestaurantReviews(
                        restaurantId
                )
        );
    }


    // GET USER REVIEWS
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReviewResponceDto>>
    getUserReviews(
            @PathVariable Long userId
    ) {

        return ResponseEntity.ok(
                reviewService.getUserReviews(userId)
        );
    }


    // UPDATE REVIEW
    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponceDto> updateReview(
            @PathVariable Long id,
            @Valid @RequestBody ReviewRequestDto request
    ) {

        return ResponseEntity.ok(
                reviewService.updateReview(
                        id,
                        request
                )
        );
    }


    // DELETE REVIEW
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(
            @PathVariable Long id
    ) {

        reviewService.deleteReview(id);

        return ResponseEntity.noContent().build();
    }
}