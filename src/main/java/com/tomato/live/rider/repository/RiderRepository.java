package com.tomato.live.rider.repository;

import com.tomato.live.rider.entity.Rider;
import com.tomato.live.rider.entity.RiderAvailabilityStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RiderRepository extends JpaRepository<Rider, Long> {

    Optional<Rider> findByUserId(Long userId);

    Optional<Rider> findByPhone(String phone);

    boolean existsByPhone(String phone);

    List<Rider> findAllByAvailabilityStatus(RiderAvailabilityStatus availabilityStatus);
}
