package com.vcube.restaurantservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.restaurantservice.model.FoodItems;
import com.vcube.restaurantservice.repo.FoodItemRepo;

@RestController
@RequestMapping("/fooditem")
public class FoodItemsController {
	@Autowired
	FoodItemRepo foodItemRepo;
	@PostMapping("/create") 
	 FoodItems createFoodItems(@RequestBody FoodItems foodItems){
		return foodItemRepo.save(foodItems);
	}
	@GetMapping("/getFoodItems")
	List<FoodItems>getAllFoodItems(){
		return foodItemRepo.findAll();
	}
	@GetMapping("/getFoodItemsById/{id}")
	List<FoodItems> getAllFoodItemsByResId(@PathVariable Integer id) {
	    return foodItemRepo.findByRestaurant_Id(id);
	}
	@PutMapping("/update/{id}")
	FoodItems updateFoodItems(@RequestBody FoodItems foodItems, @PathVariable Integer id) {
	    FoodItems foodItemsFromDB = foodItemRepo.findById(id).get();
	    foodItemsFromDB.setItem_name(foodItems.getItem_name());
	    foodItemsFromDB.setItem_price(foodItems.getItem_price());
	    foodItemsFromDB.setQuantity(foodItems.getQuantity());
	    return foodItemRepo.save(foodItemsFromDB);
	}
	
	@DeleteMapping("/delete/{id}")
	String deleteFoodItems(@PathVariable Integer id) {
	    foodItemRepo.deleteById(id);
	    return "Food Item Deleted";
	}

}
