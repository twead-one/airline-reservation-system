package com.airline.reservation.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Flight {
	private final UUID id;
	private final String flightNumber;
	private final String origin;
	private final String destination;
	private final Instant departureTime;
	private final Aircraft aircraft;

	public Flight(UUID id, String flightNumber, String origin, String destination, Instant departureTime,
			Aircraft aircraft) {
		this.id = Objects.requireNonNull(id, "id");
		this.flightNumber = requireText(flightNumber, "flightNumber");
		this.origin = requireText(origin, "origin");
		this.destination = requireText(destination, "destination");
		this.departureTime = Objects.requireNonNull(departureTime, "departureTime");
		this.aircraft = Objects.requireNonNull(aircraft, "aircraft");
	}

	public UUID getId() {
		return id;
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public String getOrigin() {
		return origin;
	}

	public String getDestination() {
		return destination;
	}

	public Instant getDepartureTime() {
		return departureTime;
	}

	public Aircraft getAircraft() {
		return aircraft;
	}

	private static String requireText(String value, String fieldName) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(fieldName + " must not be blank");
		}
		return value;
	}
}
