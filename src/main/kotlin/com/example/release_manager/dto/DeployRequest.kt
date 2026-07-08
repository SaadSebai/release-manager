package com.example.release_manager.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive

data class DeployRequest(@field:NotBlank val name: String, @field:Positive val version: Int)
