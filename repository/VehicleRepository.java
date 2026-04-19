package repository;

import model.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import response.VehicleResponse;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("""
        SELECT new response.VehicleResponse(
            v.id,
            v.licensePlate,
            v.color,
            v.carType
        )
        FROM Vehicle v
        WHERE (:keyword IS NULL 
               OR LOWER(v.licensePlate) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(v.color) LIKE LOWER(CONCAT('%', :keyword, '%')))
    """)
    Page<VehicleResponse> findAllByKeyword(
            @Param("keyword") String keyword,
            Pageable pageable
    );
}
