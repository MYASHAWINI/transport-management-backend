package com.example.transport.repository;

import com.example.transport.entity.CollectionEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollectionRepository extends JpaRepository<CollectionEntry, Long> {
}
