package com.app.dto;

import lombok.Data;

@Data
public class PolicyDTO {
    private Long id;
    private String policyNumber;
    private String type;
    private Double premium;
}

