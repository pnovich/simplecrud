package com.example.poc_demo.repository;

import com.example.poc_demo.model.Entry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EntryRepository extends JpaRepository<Entry, Long> {
    List<Entry> findByUserUid(String userUid);
    Optional<Entry> findByUid(String uid);
    boolean existsByUid(String uid);
    List<Entry> findByIsActive(Boolean isActive);
}
