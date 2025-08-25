package com.example.demo.Repositary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Domain.SubscriptionType;
import com.example.demo.entity.Vechiles;

@Repository
public interface VechileRepositary  extends JpaRepository<Vechiles,Long>{
	List<Vechiles> findByDealer_SubscriptionType(SubscriptionType subscriptionType);

}
