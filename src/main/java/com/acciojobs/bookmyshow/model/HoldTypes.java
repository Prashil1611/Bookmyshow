package com.acciojobs.bookmyshow.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public class HoldTypes {

    public record Input(@NotNull @Positive Long customerId,
                        @NotEmpty @Size(max = 8) List<@NotNull @Positive Long> showSeatIds){

    }

    public record SeatPrice(long showSeatId, int priceRupees){

    }

    public record View(String ref,
                       long showId,
                       List<SeatPrice> showSeatIds,
                       int totlalRupees,
                       long expiresAt){

    }

    public record BookingActionInput(@NotNull @Positive Long customerId){

    }

    public record BookingActionView(String ref,
                                    List<Long> showSeatIds,
                                    String state){

    }

    public record CancellationView(String ref,
                                   String state){

    }

    public record BookingListItem(String ref,
                                  long showId,
                                  String state,
                                  long createdAt){

    }

    public record BookingSeatView(long showSeatId,
                                   String label,
                                   int priceRepees){

    }

    public record BookingView(String ref,
                              long showId,
                              String state,
                              Long expireAt,
                              List<BookingSeatView> seats,
                              long totalPrice){

    }
}
