package com.code.jordan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.code.jordan.entity.FoodItems;

public interface FoodItemRepository extends JpaRepository<FoodItems, Long> {
    
}
