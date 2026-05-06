package com.practice.exam.Service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.practice.exam.DTO.RideResponse;
import com.practice.exam.Entity.Ride;

@Service
public class RideService {
	List<Ride> rides = Arrays.asList(
			new Ride(1,200,true,60),
			new Ride(2,150,false,40),
			new Ride(3,300,true,80));
	
	public RideResponse getSurgeRides() {
		List<Ride> surgeRides=rides.stream()
				.filter(r->r.getPeakTime()==true)
				.filter(r->r.getDemand()>50)
				.map(r->{
					r.setFare(r.getFare()*1.25);
					return r;
				})
				.toList();
		
		int totalRides = surgeRides.size();
		double totalFare = surgeRides.stream()
				.mapToDouble(Ride::getFare)
				.sum();
		return new RideResponse(totalRides, totalFare, surgeRides);
	}
}
