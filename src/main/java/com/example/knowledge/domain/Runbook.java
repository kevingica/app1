package com.example.knowledge.domain;


import javax.persistence.*;
import lombok.*;


@Entity
@Table(name = "runbooks")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Runbook {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false)
    @JoinColumn(name = "service_id")
    private ServiceEntity service;


    @Column(nullable = false, length = 160)
    private String title;


    @Lob
    private String markdown;


    @Column(length = 120)
    private String severity;
}