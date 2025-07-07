package com.app.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.app.dto.PolicyDTO;

@FeignClient(name = "policy-service")
public interface PolicyClient {
    @GetMapping("/policies/{id}")
    PolicyDTO getPolicyById(@PathVariable Long id);
}

