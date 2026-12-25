package com.airline.reservation.repository;

import com.airline.reservation.domain.Flight;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InMemoryFlightRepository implements FlightRepository {
	private final HashMap<UUID, Flight> flights = new HashMap<>();

	@Override
	public void save(Flight flight) {
		Objects.requireNonNull(flight, "flight");
		if (flights.putIfAbsent(flight.getId(), flight) != null) {
			throw new IllegalArgumentException("A flight with this ID already exists: " + flight.getId());
		}
	}

	@Override
	public Optional<Flight> findById(UUID id) {
		return Optional.ofNullable(flights.get(Objects.requireNonNull(id, "id")));
	}

	@Override
	public List<Flight> findAll() {
		return List.copyOf(flights.values());
	}

	@Override
	public boolean deleteById(UUID id) {
		return flights.remove(Objects.requireNonNull(id, "id")) != null;
	}

	@Override
	public List<Flight> findByRoute(String origin, String destination) {
		Objects.requireNonNull(origin, "origin");
		Objects.requireNonNull(destination, "destination");
		return flights.values().stream()
				.filter(flight -> flight.getOrigin().equalsIgnoreCase(origin)
						&& flight.getDestination().equalsIgnoreCase(destination))
				.sorted(Comparator.comparing(Flight::getDepartureTime))
				.toList();
	}
}
