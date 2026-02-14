package com.example.Product.Service.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Table
public enum BookingStatus {

    //TODO [Reverse Engineering] generate columns from DB
    SCHEDULED,
    Canceled,
CAR_ARRIVED,
    ASSIGNING_DRIVER,
    IN_RIDE,
    COMPLETED
}