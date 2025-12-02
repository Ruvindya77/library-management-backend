package com.example.library_management.service;

import com.example.library_management.entity.Reservation;
import com.example.library_management.entity.Book;
import com.example.library_management.repository.ReservationRepository;
import com.example.library_management.repository.BookRepository;

import com.example.library_management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service

public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public ReservationService(ReservationRepository reservationRepository,

                              BookRepository bookRepository,
                              UserRepository userRepository) {
        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;

    }


    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation createReservation(Long userId, Long bookId, int days) {
        Reservation reservation = new Reservation();
        reservation.setUser(userRepository.findById(userId).orElseThrow());
        Book book = bookRepository.findById(bookId).orElseThrow();


        book.setStatus("RESERVED");
        bookRepository.save(book);

        reservation.setBook(book);


        reservation.setReservationDate(LocalDate.now());
        reservation.setDueDate(LocalDate.now().plusDays(days));
        reservation.setStatus("ACTIVE");


        return reservationRepository.save(reservation);
    }

    public Reservation updateReservationStatus(Long id, String status) {
        Reservation reservation = reservationRepository.findById(id).orElseThrow();
        reservation.setStatus(status);


        if ("RETURNED".equalsIgnoreCase(status)) {
            Book book = reservation.getBook();
            book.setStatus("AVAILABLE");
            bookRepository.save(book);
        }

        return reservationRepository.save(reservation);
    }


    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElseThrow();
    }

    public List<Reservation> getReservationsByUser(Long userId) {
        return reservationRepository.findByUser_Id(userId);
    }




}
