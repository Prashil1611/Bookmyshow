package com.acciojobs.bookmyshow.repository;

import com.acciojobs.bookmyshow.entity.HoldClaim;
import com.acciojobs.bookmyshow.entity.HoldLine;
import com.acciojobs.bookmyshow.entity.HoldLineId;
import jakarta.persistence.Entity;
import jakarta.persistence.LockModeType;
import org.springdoc.core.converters.models.PageableAsQueryParam;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface HoldingLineRepository extends JpaRepository<HoldLine, HoldLineId> {

    @EntityGraph(attributePaths = "showSeat.physicalSeat")
    List<HoldLine> findByIdRefAndBookingCustomerIdOrderByIdSeatIdAsc(String ref, long customerId);


}