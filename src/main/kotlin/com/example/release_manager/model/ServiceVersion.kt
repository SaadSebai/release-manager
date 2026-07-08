package com.example.release_manager.model

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
class ServiceVersion(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val name: String,

    val version: Int,

    @ManyToOne
    @JoinColumn(name = "system_version")
    @JsonIgnore
    val systemVersion: SystemVersion
)
