package com.example.release_manager.repository

import com.example.release_manager.model.SystemVersion
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface SystemVersionRepository : JpaRepository<SystemVersion, Int> {

    fun findByVersion(version: Int): SystemVersion?
    fun findTopByOrderByVersionDesc(): SystemVersion?
}
