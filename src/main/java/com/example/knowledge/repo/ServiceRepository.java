package com.example.knowledge.repo;


import com.example.knowledge.domain.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
    Optional<ServiceEntity> findByNameIgnoreCase(String name);
}
