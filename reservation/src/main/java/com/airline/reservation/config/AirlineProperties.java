package com.airline.reservation.config;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "airline")
public record AirlineProperties(String name, BookingProperties booking) {
	public record BookingProperties(Duration reservationTimeout, int maxPassengers, boolean enabled) {
	}
}
