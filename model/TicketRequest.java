package model;

import lombok.Data;

@Data
public class TicketRequest {
    private Long vehicleId;
    private Long zoneId;
}
