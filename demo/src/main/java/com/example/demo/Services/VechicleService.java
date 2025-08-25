package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Domain.SubscriptionType;
import com.example.demo.Repositary.VechileRepositary;
import com.example.demo.entity.Vechiles;

@Service
public class VechicleService {
	@Autowired
	private VechileRepositary vechileRepositary;
	// Get all the vechicles
	public List<Vechiles>getAllUsers(){
		return vechileRepositary.findAll();
		
	}
	// create a new Vechile
	public Vechiles createVechile(Vechiles vechiles) {
		return vechileRepositary.save(vechiles);
	}
	// get All the Subscription
	public List<Vechiles> getPremiumDealerVehicles() {
        return vechileRepositary.findByDealer_SubscriptionType(SubscriptionType.PREMIUM);
    }
	

}
