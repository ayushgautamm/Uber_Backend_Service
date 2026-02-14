package com.example.Product.Service.adapter;

import com.example.Product.Service.dto.CreateReviewDto;
import com.example.Product.Service.models.Review;

public interface CreateReviewDtoToReviewAdapter {

    public Review convertDto(CreateReviewDto createReviewDto);
}
