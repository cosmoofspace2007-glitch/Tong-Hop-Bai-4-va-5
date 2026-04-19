package controller;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import response.ApiResponse;
import response.PageResponse;
import response.VehicleResponse;
import service.VehicleService;


@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;


    @GetMapping
    public ApiResponse<PageResponse<VehicleResponse>> getVehicles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String direction,
            @RequestParam(required = false) String keyword
    ) {


        Page<VehicleResponse> pageData =
                vehicleService.getPagedVehicles(page, size, sortBy, direction, keyword);


        PageResponse<VehicleResponse> pageResponse = PageResponse.<VehicleResponse>builder()
                .items(pageData.getContent())
                .page(pageData.getNumber())
                .size(pageData.getSize())
                .totalItems(pageData.getTotalElements())
                .totalPages(pageData.getTotalPages())
                .build();

        return ApiResponse.<PageResponse<VehicleResponse>>builder()
                .success(true)
                .message("Get vehicles successfully")
                .data(pageResponse)
                .build();
    }
}

