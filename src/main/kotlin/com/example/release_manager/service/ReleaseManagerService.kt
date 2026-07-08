package com.example.release_manager.service

import com.example.release_manager.dto.DeployRequest
import com.example.release_manager.dto.ServiceResponse
import com.example.release_manager.exception.SystemVersionNotFoundException
import com.example.release_manager.model.ServiceVersion
import com.example.release_manager.model.SystemVersion
import com.example.release_manager.repository.SystemVersionRepository
import org.springframework.stereotype.Service

@Service
class ReleaseManagerService(private val systemVersionRepository: SystemVersionRepository) {
    fun deploy(request: DeployRequest): Int {
        val latest = systemVersionRepository.findTopByOrderByVersionDesc()

        if (latest == null) {
            return createFirstSystemVersion(request)
        }

        if (!hasVersionChanged(latest, request)) {
            return latest.version
        }

        return createNextSystemVersion(latest, request)
    }

    fun getServices(systemVersion: Int): List<ServiceResponse> {
        val version =
                systemVersionRepository.findByVersion(systemVersion)
                        ?: throw SystemVersionNotFoundException(systemVersion)

        return version.services.map { ServiceResponse(name = it.name, version = it.version) }
    }

    private fun hasVersionChanged(latest: SystemVersion, request: DeployRequest): Boolean {

        val service = latest.services.find { it.name == request.name }

        return service == null || service.version != request.version
    }

    private fun createFirstSystemVersion(request: DeployRequest): Int {

        val systemVersion = SystemVersion(version = 1)

        systemVersion.services.add(
                ServiceVersion(
                        name = request.name,
                        version = request.version,
                        systemVersion = systemVersion
                )
        )

        systemVersionRepository.save(systemVersion)

        return systemVersion.version
    }

    private fun createNextSystemVersion(latest: SystemVersion, request: DeployRequest): Int {

        val newSystemVersion = SystemVersion(version = latest.version + 1)

        latest.services.forEach { service ->
            val newService =
                    if (service.name == request.name) {
                        ServiceVersion(
                                name = service.name,
                                version = request.version,
                                systemVersion = newSystemVersion
                        )
                    } else {
                        ServiceVersion(
                                name = service.name,
                                version = service.version,
                                systemVersion = newSystemVersion
                        )
                    }

            newSystemVersion.services.add(newService)
        }

        if (latest.services.none { it.name == request.name }) {
            newSystemVersion.services.add(
                    ServiceVersion(
                            name = request.name,
                            version = request.version,
                            systemVersion = newSystemVersion
                    )
            )
        }

        systemVersionRepository.save(newSystemVersion)

        return newSystemVersion.version
    }
}
