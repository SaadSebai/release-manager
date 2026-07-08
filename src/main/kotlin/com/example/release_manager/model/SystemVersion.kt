package com.example.release_manager.model

import jakarta.persistence.CascadeType
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.FetchType

@Entity
class SystemVersion(
    
    @Id
    val version: Int, 

    @OneToMany(
        mappedBy = "systemVersion",
        cascade = [CascadeType.ALL],
        orphanRemoval = true,
        fetch = FetchType.EAGER
    )
    val services: MutableList<ServiceVersion> = mutableListOf()
)
