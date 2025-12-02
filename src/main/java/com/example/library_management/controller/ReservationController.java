
package com.example.library_management.controller;

import com.example.library_management.entity.Reservation;
import com.example.library_management.service.ReservationService;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;


@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // USER can create reservation
    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public Reservation createReservation(@RequestParam Long userId,
                                         @RequestParam Long bookId,
                                         @RequestParam int days) {
        return reservationService.createReservation(userId, bookId, days);
    }

    // USER can view own reservations
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/my")
    public List<Reservation> getMyReservations(@RequestParam Long userId) {
        return reservationService.getReservationsByUser(userId);
    }

    // LIBRARIAN can update reservation status
    @PreAuthorize("hasRole('LIBRARIAN')")
    @PatchMapping("/{id}/status")
    public Reservation updateReservationStatus(@PathVariable Long id,
                                               @RequestParam String status) {
        return reservationService.updateReservationStatus(id, status);
    }
}
