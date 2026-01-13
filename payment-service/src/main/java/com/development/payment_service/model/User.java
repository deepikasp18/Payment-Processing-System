package com.development.payment_service.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class User {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
}