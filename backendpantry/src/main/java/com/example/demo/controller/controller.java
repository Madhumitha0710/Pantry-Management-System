package com.example.demo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.pantrymodel;

@RestController
@RequestMapping("/addfood")
@CrossOrigin(origins = "http://localhost:4200") 
public class controller {
	
	@PostMapping
    public Map<String, String> addFood(@RequestBody pantrymodel pantrymodel) { 
		System.out.println("=== New Food Received ===");
        System.out.println("Food ID      : " + pantrymodel.getId());
        System.out.println("Food Name    : " + pantrymodel.getName());
        System.out.println("Food Quantity: " + pantrymodel.getQuantity());
        System.out.println("=========================");
        return Map.of("message", "Food saved successfully!");
    }
	
}
