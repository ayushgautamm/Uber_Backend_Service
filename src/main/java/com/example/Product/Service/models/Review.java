package com.example.Product.Service.models;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Entity

@Inheritance(strategy = InheritanceType.JOINED)
@Table(name ="bookingreview")
public class Review extends BaseModel {


    @Column(nullable = false)
    private String content;
    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;



    private Double rating;

    @Override
    public String toString() {
        return "Review: " + this.content + " " + this.rating +  "booking"+ this.getBooking().getId() + this.createdAt;
    }
}

