package com.example.multitenant.multitenant;


import com.example.multitenant.service.TenantService;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class TenantFilter implements Filter {
    @Autowired
    private TenantService tenantService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;

        HttpServletResponse httpResponse = (HttpServletResponse) response;



        // ✅ Ye line define karti hai "path"
        String path = httpRequest.getRequestURI();
        // 1️⃣ Host name nikal lo
        String host = httpRequest.getServerName();
//        System.out.println("🌐 Host received: " + host);

        // 🧠 1️⃣ Skip tenant check for public endpoints
        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        // 2️⃣ Subdomain nikal lo
        String tenantName = extractTenantFromHost(host);
//        System.out.println("🏷 Extracted Tenant: " + tenantName);


        // ✅ Validate tenant from DB (instance method call)
        if (!tenantService.isValidTenant(tenantName)) {
            System.out.println("❌ Invalid or inactive tenant: " + tenantName);
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid Tenant");
            return;
        }


        if (tenantName != null) {
            TenantContext.setCurrentTenant(tenantName);
        }

        try {
            chain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }

    private boolean isPublicPath(String path) {
        // ✅ Paths that should NOT require a tenant
        return path.startsWith("/api/tenants/register")
                || path.startsWith("/register")
                || path.startsWith("/swagger")
                || path.equals("/");
    }


    // Helper function to extract tenant from host name
    private String extractTenantFromHost(String host) {

        // lvh.me ya production domain ke liye
        String[] parts = host.split("\\.");
        if (parts.length > 2) {
            return parts[0]; // tenant1.myapp.com → tenant1
        }

        return null;



    }
}
