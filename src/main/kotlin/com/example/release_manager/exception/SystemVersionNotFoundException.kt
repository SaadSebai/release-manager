package com.example.release_manager.exception

class SystemVersionNotFoundException(version: Int) :
        RuntimeException("System version $version not found")
