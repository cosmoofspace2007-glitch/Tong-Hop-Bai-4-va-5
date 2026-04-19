package controller;


import lombok.RequiredArgsConstructor;
import model.TicketRequest;
import org.springframework.web.bind.annotation.*;
import response.ApiResponse;
import response.TicketResponse;
import response.TicketSummaryResponse;
import service.ParkingService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final ParkingService parkingService;

    // CHECK-IN
    @PostMapping("/check-in")
    public ApiResponse<TicketResponse> checkIn(@RequestBody TicketRequest request) {
        return ApiResponse.<TicketResponse>builder()
                .success(true)
                .message("Check-in success")
                .data(parkingService.checkIn(request))
                .build();
    }


    @PutMapping("/check-out/{vehicleId}")
    public ApiResponse<TicketResponse> checkOut(@PathVariable Long vehicleId) {
        return ApiResponse.<TicketResponse>builder()
                .success(true)
                .message("Check-out success")
                .data(parkingService.checkOut(vehicleId))
                .build();
    }

    @GetMapping("/summary")
    public ApiResponse<List<TicketSummaryResponse>> getSummary() {

        return ApiResponse.<List<TicketSummaryResponse>>builder()
                .success(true)
                .message("Get ticket summary successfully")
                .data(parkingService.getTodayTickets())
                .build();
    }
}
