package com.example.release_manager.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(SystemVersionNotFoundException::class)
    fun handleSystemVersionNotFound(ex: SystemVersionNotFoundException): ResponseEntity<String> {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.message)
    }
}
