package com.acciojobs.bookmyshow.repository;

import com.acciojobs.bookmyshow.entity.HoldBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface HoldBookingRepository extends JpaRepository<HoldBooking, String > {

    @Query(value = "SELECT COUNT(*) FROM bms_show WHERE id = :showId AND starts_at > UTC_TIMESTAMP() + INTERVAL 330 MINUTES", nativeQuery = true)
    long countFutureShows(@Param("showId") long showId);

    @Query(value = "SELECT CAST(UNIX_TIMESTAMP(NOW(3)) * 1000 AS SIGNED)", nativeQuery = true)
    long currentTimeMillis();

}
