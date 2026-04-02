package com.code.jordan.controlles;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.code.jordan.entity.FoodItems;
import com.code.jordan.repository.FoodItemRepository;

@RestController
@RequestMapping("/api/foods")
public class FoodItemController {

    private final FoodItemRepository foodItemRepository;

    public FoodItemController(FoodItemRepository foodItemRepository){
        this.foodItemRepository =foodItemRepository;
    }

    //get all 
    @GetMapping
    public List<FoodItems> getallFooditems(){
        return foodItemRepository.findAll();
    }

    //create
    @PostMapping
    public FoodItems createFooditem(FoodItems foodItems){
        return foodItemRepository.save(foodItems);
    }
    
    @GetMapping("/{id}")
    public FoodItems getFooditemById(@PathVariable int id){
        return foodItemRepository.findById((long) id).orElse(null);
    }

    @PutMapping("/{id}")
    public FoodItems updateFooditem(@PathVariable int id, FoodItems foodItemsDetails){
        FoodItems foodItems=foodItemRepository.findById((long) id).orElse(null);
        if(foodItems != null){
            foodItems.setName(foodItemsDetails.getName());
            foodItems.setPrice(foodItemsDetails.getPrice());
            return foodItemRepository.save(foodItems);
        }
        return null;
        
    }

    //delete 
    @DeleteMapping("/{id}")
    public void deleteFooditemById(@PathVariable int id){
        foodItemRepository.deleteById((long) id);
    }


}
