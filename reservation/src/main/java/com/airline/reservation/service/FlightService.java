package com.airline.reservation.service;

import com.airline.reservation.domain.Flight;
import com.airline.reservation.exception.FlightNotFoundException;
import com.airline.reservation.repository.FlightRepository;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class FlightService {
	private final FlightRepository flightRepository;

	public FlightService(FlightRepository flightRepository) {
		this.flightRepository = Objects.requireNonNull(flightRepository, "flightRepository");
	}

	public Flight createFlight(Flight flight) {
		flightRepository.save(flight);
		return flight;
	}

	public Flight findFlightById(UUID id) {
		return flightRepository.findById(id)
				.orElseThrow(() -> new FlightNotFoundException(id));
	}

	public List<Flight> listAllFlights() {
		return flightRepository.findAll();
	}

	public List<Flight> searchFlightsByRoute(String origin, String destination) {
		return flightRepository.findByRoute(origin, destination);
	}

	public void deleteFlight(UUID id) {
		if (!flightRepository.deleteById(id)) {
			throw new FlightNotFoundException(id);
		}
	}
}
