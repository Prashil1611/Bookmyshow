package com.acciojobs.bookmyshow.repository;

import com.acciojobs.bookmyshow.entity.HoldClaim;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface HoldClaimRepository extends JpaRepository<HoldClaim, Long> {

    @Modifying
    @Query("DELETE FROM HoldClaim c where c.seatId = : seatId AND c.deadline IS NOT NULL AND c.deadline <= :now")
    void deleteExpired(@Param("seatId") long seatId, @Param("now") long now);


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM HoldClaim c WHERE c.seatId = :seatId")
    Optional<HoldClaim> findForUpdate(@Param("seatId") long seatId);

    List<HoldClaim> findBySeatIdIn(Collection<Long> seatIds);

    // set deadline to null for all held seats
    @Modifying
    @Query(value = "UPDATE bms_claim SET deadline = NULL WHERE seat_id = :seatId AND ref = :ref AND deadline > UNIX_TIMESTAMP(NOW(3))*1000",
    nativeQuery = true)
    int confirmActiveClaim(@Param("seatId") long seatId, @Param("ref") String ref);

    Optional<HoldClaim> findByRef(String ref);

    void deleteBySeatIdAndRef(long seatId, String ref);

}
