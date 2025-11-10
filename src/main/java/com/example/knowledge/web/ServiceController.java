package com.example.knowledge.web;


import com.example.knowledge.domain.ServiceEntity;
import com.example.knowledge.service.ServiceCatalogService;
import com.example.knowledge.web.dto.CreateServiceRequest;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/services")
@Tag(name = "Services")
public class ServiceController {
    private final ServiceCatalogService svc;
    public ServiceController(ServiceCatalogService svc) { this.svc = svc; }


    @GetMapping
    public List<ServiceEntity> list() { return svc.listServices(); }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceEntity create(@RequestBody CreateServiceRequest req) {
        ServiceEntity s = ServiceEntity.builder()
                .name(req.getName())
                .owner(req.getOwner())
                .description(req.getDescription())
                .build();
        return svc.createService(s);
    }
}
