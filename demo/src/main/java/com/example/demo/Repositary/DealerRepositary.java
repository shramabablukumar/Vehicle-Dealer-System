package com.example.demo.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Dealer;

@Repository
public interface DealerRepositary  extends JpaRepository<Dealer,Long>{

}
