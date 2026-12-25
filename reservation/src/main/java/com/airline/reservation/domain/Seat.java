package com.airline.reservation.domain;

import java.util.Objects;
import java.util.UUID;

public record Seat(UUID id, String seatNumber, SeatClass seatClass) {
	public Seat {
		Objects.requireNonNull(id, "id");
		Objects.requireNonNull(seatClass, "seatClass");
		if (seatNumber == null || seatNumber.isBlank()) {
			throw new IllegalArgumentException("seatNumber must not be blank");
		}
	}
}
