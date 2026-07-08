package com.example.release_manager.controller

import com.example.release_manager.dto.DeployRequest
import com.example.release_manager.dto.ServiceResponse
import com.example.release_manager.service.ReleaseManagerService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class DeploymentController(private val releaseManagerService: ReleaseManagerService) {

    @PostMapping("/deploy")
    fun deploy(@Valid @RequestBody request: DeployRequest): Int {
        return releaseManagerService.deploy(request)
    }

    @GetMapping("/services")
    fun getServices(@RequestParam systemVersion: Int): List<ServiceResponse> {
        return releaseManagerService.getServices(systemVersion)
    }
}
