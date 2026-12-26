package com.airline.reservation.config;

import com.airline.reservation.id.FlightIdGenerator;
import com.airline.reservation.id.RandomFlightIdGenerator;
import com.airline.reservation.id.SequentialFlightIdGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class FlightConfiguration {
	@Bean
	@Profile("dev")
	public FlightIdGenerator sequentialFlightIdGenerator() {
		return new SequentialFlightIdGenerator();
	}

	@Bean
	@Profile("!dev")
	public FlightIdGenerator randomFlightIdGenerator() {
		return new RandomFlightIdGenerator();
	}
}
