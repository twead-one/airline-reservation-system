package com.airline.reservation.id;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class SequentialFlightIdGenerator implements FlightIdGenerator {
	private final AtomicLong counter = new AtomicLong();

	@Override
	public UUID generate() {
		return new UUID(0L, counter.incrementAndGet());
	}
}
