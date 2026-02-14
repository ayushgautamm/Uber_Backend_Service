package com.example.Product.Service.dto;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDto {
    private Long id;
    private String content;
    private Double rating;
    private Long bookingId;
    private Date createdAt;
    private Date updatedAt;


}
