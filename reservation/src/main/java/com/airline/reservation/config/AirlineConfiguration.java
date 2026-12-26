package com.airline.reservation.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AirlineConfiguration {
	private static final Logger logger = LoggerFactory.getLogger(AirlineConfiguration.class);

	@Bean
	public ApplicationRunner logAirlineProperties(AirlineProperties properties) {
		return args -> logger.info(
				"Airline configuration: name={}, reservationTimeout={}, maxPassengers={}, bookingEnabled={}",
				properties.name(),
				properties.booking().reservationTimeout(),
				properties.booking().maxPassengers(),
				properties.booking().enabled());
	}
}
