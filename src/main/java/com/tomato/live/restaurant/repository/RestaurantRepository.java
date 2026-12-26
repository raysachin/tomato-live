package com.tomato.live.restaurant.repository;

import com.tomato.live.restaurant.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    Optional<Restaurant> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
