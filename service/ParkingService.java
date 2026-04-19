package service;



import model.TicketRequest;
import response.TicketResponse;
import response.TicketSummaryResponse;

import java.util.List;

public interface ParkingService {
    TicketResponse checkIn(TicketRequest request);
    TicketResponse checkOut(Long vehicleId);
    List<TicketSummaryResponse> getTodayTickets();
}
