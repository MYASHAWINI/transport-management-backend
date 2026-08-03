package com.example.transport.repository;

import com.example.transport.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {
	java.util.Optional<Bus> findByBusNumber(String busNumber);
}
