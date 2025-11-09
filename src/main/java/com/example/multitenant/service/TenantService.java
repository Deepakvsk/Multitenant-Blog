package com.example.multitenant.service;

import com.example.multitenant.entity.Tenant;
import com.example.multitenant.repository.TenantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class TenantService {
    @Autowired
    private TenantRepository tenantRepository;

//    Register tenant
    public Tenant registerTenant(Tenant tenant) {
        if (tenantRepository.findByName(tenant.getName()).isPresent()) {
            throw new RuntimeException("Tenant already exists");
        }
        tenant.setActive(true);
        return tenantRepository.save(tenant);
    }

// check isvalid tenant
    public boolean isValidTenant(String tenantName) {
        if (tenantName == null || tenantName.isEmpty()) {
            return false;
        }
        Optional<Tenant> tenant = tenantRepository.findByNameAndActiveTrue(tenantName);
        return tenant.isPresent();
    }
}
