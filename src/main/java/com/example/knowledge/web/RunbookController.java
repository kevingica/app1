package com.example.knowledge.web;


import com.example.knowledge.domain.Runbook;
import com.example.knowledge.domain.ServiceEntity;
import com.example.knowledge.repo.ServiceRepository;
import com.example.knowledge.service.ServiceCatalogService;
import com.example.knowledge.web.dto.CreateRunbookRequest;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/runbooks")
@Tag(name = "Runbooks")
public class RunbookController {
    private final ServiceCatalogService svc;
    private final ServiceRepository services;


    public RunbookController(ServiceCatalogService svc, ServiceRepository services) {
        this.svc = svc; this.services = services;
    }


    @GetMapping("/by-service/{serviceId}")
    public List<Runbook> byService(@PathVariable Long serviceId) { return svc.listRunbooks(serviceId); }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Runbook create(@RequestBody CreateRunbookRequest req) {
        ServiceEntity s = services.findById(req.getServiceId()).orElseThrow();
        Runbook r = Runbook.builder()
                .service(s)
                .title(req.getTitle())
                .markdown(req.getMarkdown())
                .severity(req.getSeverity())
                .build();
        return svc.createRunbook(r);
    }
}