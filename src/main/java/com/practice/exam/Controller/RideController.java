package com.practice.exam.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.exam.DTO.RideResponse;
import com.practice.exam.Service.RideService;

@RestController
@RequestMapping("/api/rides")
public class RideController {
	@Autowired
	private RideService rs;
	
	@GetMapping("/surge")
	public RideResponse getSurgeRides(){
		return rs.getSurgeRides();
	}
}
