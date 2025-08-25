package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Services.VechicleService;
import com.example.demo.entity.Vechiles;

@RestController
@RequestMapping("/api/vehicles")
public class VechicleController{
	@Autowired
	private VechicleService vechicleService;
	
	@GetMapping
	public List<Vechiles>getAll(){
		return vechicleService.getAllUsers();
		
		
	}
	@PostMapping
	public Vechiles Create(@RequestBody Vechiles vechiles) {
		return vechicleService.createVechile(vechiles);
		
	}
	@GetMapping("/Premium")
	public List<Vechiles>getPremiumDealervechiles(){
		return vechicleService.getPremiumDealerVehicles();
	}
	
	

}
