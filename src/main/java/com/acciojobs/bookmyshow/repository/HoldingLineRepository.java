package com.acciojobs.bookmyshow.repository;

import com.acciojobs.bookmyshow.entity.HoldClaim;
import com.acciojobs.bookmyshow.entity.HoldLine;
import com.acciojobs.bookmyshow.entity.HoldLineId;
import jakarta.persistence.LockModeType;
import org.springdoc.core.converters.models.PageableAsQueryParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface HoldingLineRepository extends JpaRepository<HoldLine, HoldLineId> {



}