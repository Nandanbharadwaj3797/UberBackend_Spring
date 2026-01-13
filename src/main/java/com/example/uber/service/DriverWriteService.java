package com.example.uber.service;

import com.example.uber.dto.DriverRequest;
import com.example.uber.dto.DriverResponse;

/**
 * Interface for Driver write operations
 * Following Interface Segregation Principle
 */
public interface DriverWriteService {
    DriverResponse create(DriverRequest request);
    DriverResponse update(Long id, DriverRequest request);
    void deleteById(Long id);
}