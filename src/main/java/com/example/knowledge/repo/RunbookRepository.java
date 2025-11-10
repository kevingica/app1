package com.example.knowledge.repo;


import com.example.knowledge.domain.Runbook;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface RunbookRepository extends JpaRepository<Runbook, Long> {
    List<Runbook> findByServiceId(Long serviceId);
    List<Runbook> findByTitleContainingIgnoreCase(String q);
}