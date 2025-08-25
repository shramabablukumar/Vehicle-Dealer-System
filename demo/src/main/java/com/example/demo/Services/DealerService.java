package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repositary.DealerRepositary;
import com.example.demo.entity.Dealer;

@Service
public class DealerService {
	@Autowired
	private DealerRepositary dealerRepositary;
	
	// get All the Data
	public List<Dealer>getAllDealers(){
		return dealerRepositary.findAll();
		
	}
	// Get Dealer By id
	public Optional<Dealer>getDealerById(Long id){
		return dealerRepositary.findById(id);
		
	}
	// create Dealer
	public Dealer CreateDealer(Dealer dealer) {
		return dealerRepositary.save(dealer);
	}
	// update Dealer
	public Dealer UpdateDelaer(Long id ,Dealer dealer) {
		dealer.setId(id);
		return dealerRepositary.save(dealer);
	}
	// delete the 
	public void deleteDealer(Long id) {
		 dealerRepositary.deleteById(id);
	}

}
