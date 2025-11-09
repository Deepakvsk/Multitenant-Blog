package com.example.multitenant.multitenant;

import org.springframework.stereotype.Component;

@Component
public class TenantContext {
    public  static final ThreadLocal<String> currentTenant = new ThreadLocal<>();

    public static void setCurrentTenant(String tenantId){
        currentTenant.set(tenantId);
    }

    public static String getCurrentTenant(){
        return currentTenant.get();
    }

    public static void clear(){
        currentTenant.remove();
    }



}
