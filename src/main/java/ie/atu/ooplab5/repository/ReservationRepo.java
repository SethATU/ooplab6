package ie.atu.ooplab5.repository;

import ie.atu.ooplab5.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepo extends JpaRepository<Reservation, Long> {
    List<Reservation> findByReservationDate(LocalDate ReservationDate);
    List<Reservation> findByEquipmentTag(String equipmentTag);
    List<Reservation> findByStudentEmail(String studentEmail);
}
