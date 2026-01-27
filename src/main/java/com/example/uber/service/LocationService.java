package com.example.uber.service;


import java.util.List;

import com.example.uber.dto.DriverLocationDTO;

public interface LocationService {

    Boolean saveDriverLocation(Integer driverId, Double latitude, Double longitude);

    List<DriverLocationDTO> getNearbyDrivers(Double latitude, Double longitude, Double radius);

}