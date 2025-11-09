package com.example.multitenant.controller;

import com.example.multitenant.entity.Tenant;
import com.example.multitenant.multitenant.TenantContext;
import com.example.multitenant.repository.TenantRepository;
import com.example.multitenant.service.TenantService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class TenantController {

    private TenantService tenantService;

    @GetMapping("/whoami")
    public String whoami(){
        String tenant = TenantContext.getCurrentTenant();
        if (tenant == null) {
            return "No tenant found 😅";
        }

        return "Tenant = "+ tenant;

    }
    @PostMapping("/register")
    public ResponseEntity<Tenant> registerTenant(@RequestBody Tenant tenant) {
        return ResponseEntity.ok(tenantService.registerTenant(tenant));
    }
}
