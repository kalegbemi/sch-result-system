package com.sch_mgnt_app.result_system.controller;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @PersistenceContext
    private EntityManager em;

    @GetMapping("/api/health")
    public@ResponseBody String healthcheck() {
        em.createNativeQuery("select 1").getSingleResult();
        return "Database worked fine ";
    }
}

