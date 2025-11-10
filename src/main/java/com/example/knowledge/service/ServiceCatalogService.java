package com.example.knowledge.service;


import com.example.knowledge.domain.Runbook;
import com.example.knowledge.domain.ServiceEntity;
import com.example.knowledge.repo.RunbookRepository;
import com.example.knowledge.repo.ServiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;


@Service
@Transactional
public class ServiceCatalogService {
    private final ServiceRepository services;
    private final RunbookRepository runbooks;


    public ServiceCatalogService(ServiceRepository services, RunbookRepository runbooks) {
        this.services = services; this.runbooks = runbooks;
    }


    public List<ServiceEntity> listServices() { return services.findAll(); }
    public ServiceEntity createService(ServiceEntity s) { return services.save(s); }
    public List<Runbook> listRunbooks(Long serviceId) { return runbooks.findByServiceId(serviceId); }
    public Runbook createRunbook(Runbook r) { return runbooks.save(r); }
}
