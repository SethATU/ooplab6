package ie.atu.ooplab5.service;

import ie.atu.ooplab5.exception.ReservationConflictException;
import ie.atu.ooplab5.exception.ReservationNotFoundException;
import ie.atu.ooplab5.model.Reservation;
import ie.atu.ooplab5.repository.ReservationRepo;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {

    private List<Reservation> reservations;
    private final ReservationRepo reservationRepo;

    public ReservationService(ReservationRepo reservationRepo) {
        this.reservationRepo = reservationRepo;
    }

    /// Create
    public Reservation addReservation(Reservation reservation){

        reservations = reservationRepo.findAll();

        /// check for time conflicts
        for (Reservation existing : reservations) {

            /// same equipment + same date
            if (existing.getEquipmentTag().equals(reservation.getEquipmentTag()) && existing.getReservationDate().equals(reservation.getReservationDate())) {
                int existingStart = existing.getStartHour();
                int existingEnd = existingStart + existing.getDurationHours();

                int newStart = reservation.getStartHour();
                int newEnd = newStart + reservation.getDurationHours();

                /// overlap check
                if (existingStart < newEnd && newStart < existingEnd) {
                    throw new ReservationConflictException("Time Slot already booked");
                }
            }
        }
        reservationRepo.save(reservation);
        return reservation;
    }

    public List<Reservation> getAllReservations() {
        return reservationRepo.findAll();
    }

    public @Nullable Reservation getReservationById(Long id) {
        return  reservationRepo.findById(id).orElseThrow(() -> new ReservationNotFoundException("Reservation not found"));
    }
}
