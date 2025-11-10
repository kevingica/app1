package com.example.knowledge.domain;


import javax.persistence.*;
import lombok.*;


@Entity
@Table(name = "services")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ServiceEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true, length = 120)
    private String name;


    @Column(length = 255)
    private String owner;


    @Column(length = 500)
    private String description;
}