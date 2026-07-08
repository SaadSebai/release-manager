package com.example.release_manager.repository

import com.example.release_manager.model.ServiceVersion
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ServiceVersionRepository : JpaRepository<ServiceVersion, Long>