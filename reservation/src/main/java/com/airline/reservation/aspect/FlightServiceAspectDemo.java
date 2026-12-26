package com.airline.reservation.aspect;

import com.airline.reservation.service.FlightService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class FlightServiceAspectDemo {
	@Bean
	public ApplicationRunner demonstrateFlightServiceAspect(FlightService flightService) {
		return args -> flightService.listAllFlights();
	}
}
