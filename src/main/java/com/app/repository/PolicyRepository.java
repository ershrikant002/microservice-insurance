package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Policy;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
    List<Policy> findByTypeIgnoreCase(String type);
}

