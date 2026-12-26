package com.airline.reservation.exception;

import java.util.UUID;

public class FlightNotFoundException extends RuntimeException {
	public FlightNotFoundException(UUID id) {
		super("Flight not found with ID: " + id);
	}
}
