package com.example.Product.Service.repository;

import com.example.Product.Service.models.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

    Optional<Driver> findByIdAndLicenseNumber(Long id, String licenseNumber);

//    @Query(nativeQuery = true,
//            value = "SELECT * FROM driver WHERE id = :id AND license_number = :licenseNumber")
//    Optional<Driver> rawFindByLicenseNumber(@Param("id") Long id,
//                                            @Param("licenseNumber") String licenseNumber);
//
//    @Query("SELECT d from Driver as d where d.id = :id AND d.licenseNumber =:ln")
//    Optional<Driver> hqlfindByIdAndLicenseNumber(Long id, String ln);
    List<Driver> findAllByIdIn(List<Long> driversIds);
}


