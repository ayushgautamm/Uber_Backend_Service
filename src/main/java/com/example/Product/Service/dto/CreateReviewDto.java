package com.example.Product.Service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateReviewDto {

    @JsonProperty("Content")
    private String Content;

    @JsonProperty("Rating")
    private Double Rating;

    @JsonProperty("bookingId")
    private Long bookingId;
}
