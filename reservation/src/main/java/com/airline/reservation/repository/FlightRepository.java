package com.airline.reservation.repository;

import com.airline.reservation.domain.Flight;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FlightRepository {
	void save(Flight flight);

	Optional<Flight> findById(UUID id);

	List<Flight> findAll();

	boolean deleteById(UUID id);

	List<Flight> findByRoute(String origin, String destination);
}
