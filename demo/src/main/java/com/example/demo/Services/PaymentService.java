package com.example.demo.Services;

import java.util.Timer;
import java.util.TimerTask;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repositary.PaymentRepositary;
import com.example.demo.entity.Payment;

@Service
public class PaymentService {
	@Autowired
	private PaymentRepositary paymentRepositary;
	
	public Payment intitialPayment(Payment payment) {
		payment.setStatus("PENDING");
		Payment saved = paymentRepositary.save(payment);
		// similar callback after 5 sec
		new Timer().schedule(new TimerTask() {
			@Override
			public void run() {
				saved.setStatus("SUCCESS");
				paymentRepositary.save(saved);
			}
			
		},50000);
		return saved;
	}

}
