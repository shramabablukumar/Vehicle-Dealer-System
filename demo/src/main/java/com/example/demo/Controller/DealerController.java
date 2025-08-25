package com.example.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Services.DealerService;
import com.example.demo.entity.Dealer;

@RestController
@RequestMapping("/api/dealers")
public class DealerController {
	@Autowired
	private DealerService dealerService;
	@GetMapping
	public List<Dealer>getAll(){
		return dealerService.getAllDealers();
		
	}
	@GetMapping("{id}")
	public Optional<Dealer>getById(@PathVariable Long id){
		return dealerService.getDealerById(id);
	}
	@PostMapping
	public Dealer create(@RequestBody Dealer dealer) {
		return dealerService.CreateDealer(dealer);
		
	}
	@PutMapping("/{id}")
	public Dealer Update(@PathVariable Long id ,@RequestBody Dealer dealer) {
		return dealerService.UpdateDelaer(id, dealer);
	}
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		dealerService.deleteDealer(id);
		
	}

}
