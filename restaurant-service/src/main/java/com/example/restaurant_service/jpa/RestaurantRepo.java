package com.example.restaurant_service.jpa;

import com.example.restaurant_service.entities.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepo extends JpaRepository<Restaurant, String> {
}
