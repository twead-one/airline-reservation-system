package com.airline.reservation.id;

import java.util.UUID;

public class RandomFlightIdGenerator implements FlightIdGenerator {
	@Override
	public UUID generate() {
		return UUID.randomUUID();
	}
}
