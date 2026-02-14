package com.example.Product.Service.adapter;

import com.example.Product.Service.dto.CreateReviewDto;
import com.example.Product.Service.models.Booking;
import com.example.Product.Service.models.Review;
import com.example.Product.Service.repository.BookingRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class CreateReviewDtoToReviewAdapterImpl implements CreateReviewDtoToReviewAdapter {

    public BookingRepository bookingRepository;
    public CreateReviewDtoToReviewAdapterImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    @Override
    public Review convertDto(CreateReviewDto createReviewDto) {
        Optional<Booking> booking = bookingRepository.findById(createReviewDto.getBookingId());
        if(booking.isEmpty()){
            return null;
        }
        Review review = Review.builder()
                .rating(createReviewDto.getRating())
                .content(createReviewDto.getContent())
                .booking(booking.get())
                .build();
        return review;

    }
}
