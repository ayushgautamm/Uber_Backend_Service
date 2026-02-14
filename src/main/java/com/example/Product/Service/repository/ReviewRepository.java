package com.example.Product.Service.repository;

import com.example.Product.Service.models.Review;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.jpa.repository.JpaRepository;

public  interface ReviewRepository extends JpaRepository<Review,Long> {
}
