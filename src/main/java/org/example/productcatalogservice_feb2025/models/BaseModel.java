package org.example.productcatalogservice_feb2025.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Add this line!
    private Long id;
    private Date createdAt;
    private Date lastUpdatedAt;
    private State state;
}