package com.practice.cards.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;

import java.time.LocalDate;

@MappedSuperclass
@Entity
public class BaseEntity {
    private LocalDate createdAt;
    private String createdBy;
    private LocalDate updatedAt;
    private  String updatedBy;
}
