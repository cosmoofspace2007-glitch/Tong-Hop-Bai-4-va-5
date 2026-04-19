package response;

import Enum.CarType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VehicleResponse
{
    private int id;
    private String licensePlate;
    private String color;
    private CarType carType;
}
