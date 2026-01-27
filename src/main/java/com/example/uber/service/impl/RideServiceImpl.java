package com.example.uber.service.impl;


import org.springframework.stereotype.Service;

import com.example.uber.RideAcceptanceRequest;
import com.example.uber.RideAcceptanceResponse;
import com.example.uber.RideServiceGrpc;
import com.example.uber.service.BookingService;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RideServiceImpl extends RideServiceGrpc.RideServiceImplBase {

    private final BookingService bookingService;

    @Override
    public void acceptRide(RideAcceptanceRequest request, StreamObserver<RideAcceptanceResponse> responseObserver) {
        // Call the BookingService to update the ride with the new driver id.
        Boolean success = bookingService.acceptRide(
                Long.parseLong("" + request.getBookingId()),
                request.getDriverId()
        );

        RideAcceptanceResponse response = RideAcceptanceResponse.newBuilder()
                .setSuccess(success)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

}