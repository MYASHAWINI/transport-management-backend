package com.example.transport.repository;

import com.example.transport.entity.DieselEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DieselRepository extends JpaRepository<DieselEntry, Long> {
}
