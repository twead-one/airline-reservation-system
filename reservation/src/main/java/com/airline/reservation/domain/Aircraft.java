package com.airline.reservation.domain;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Aircraft {
	private final UUID id;
	private final String registration;
	private final String model;
	private final List<Seat> seats;

	public Aircraft(UUID id, String registration, String model, List<Seat> seats) {
		this.id = Objects.requireNonNull(id, "id");
		this.registration = requireText(registration, "registration");
		this.model = requireText(model, "model");
		this.seats = List.copyOf(Objects.requireNonNull(seats, "seats"));
	}

	public UUID getId() {
		return id;
	}

	public String getRegistration() {
		return registration;
	}

	public String getModel() {
		return model;
	}

	public List<Seat> getSeats() {
		return seats;
	}

	private static String requireText(String value, String fieldName) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(fieldName + " must not be blank");
		}
		return value;
	}
}
