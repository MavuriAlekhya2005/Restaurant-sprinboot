package com.vcube.restaurantservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.restaurantservice.model.Restaurant;
import com.vcube.restaurantservice.repo.RestaurantRepo;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping
public class RestaurantController {
	@Autowired
	RestaurantRepo restaurantRepo ;
	
	@GetMapping("/getAllRes")
	List<Restaurant> getAllRestaurant(){
		return restaurantRepo.findAll();
	}
	@PostMapping("/create")
	Restaurant createRestaurant(@RequestBody Restaurant restaurant) {
		return restaurantRepo.save(restaurant);
		
	}
	@GetMapping("/getRes/{id}")
	Restaurant getRestaurant(@PathVariable Integer id) {
		return restaurantRepo.findById(id).get();
	}
	@DeleteMapping("Delete/{id}")
	String deleteRestaurant(@PathVariable Integer id) {
		restaurantRepo.deleteById(id);
		return "Restaurant Deleted";
	}
	@PutMapping("/update/{id}")
	Restaurant updaterestaurant(@RequestBody Restaurant restaurant,@PathVariable Integer id) {
		Restaurant restaurantFromDB =restaurantRepo.findById(id).get();
		restaurantFromDB.setName(restaurant.getName());
		return restaurantRepo.save(restaurantFromDB);
		
	}

}
