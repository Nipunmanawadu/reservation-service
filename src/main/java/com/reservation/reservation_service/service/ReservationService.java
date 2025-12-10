package com.reservation.reservation_service.service;

import com.reservation.reservation_service.data.Reservation;
import com.reservation.reservation_service.data.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository repository;

    // Create reservation
    public Reservation createReservation(Reservation reservation) {
        return repository.save(reservation);
    }

    // Get reservations by customer
    public List<Reservation> getReservationsByCustomer(Long customerId) {
        return repository.findByCustomerId(customerId);
    }

    // ADMIN: Get all reservations
    public List<Reservation> getAllReservations() {
        return repository.findAll();
    }

    // Update reservation (admin can update multiple fields)
    public Reservation updateReservation(Long id, Reservation newData) {
        Reservation existing = repository.findById(id).orElse(null);
        if (existing != null) {
            if (newData.getPurchaseDate() != null) existing.setPurchaseDate(newData.getPurchaseDate());
            if (newData.getAdvance() != null) existing.setAdvance(newData.getAdvance());
            if (newData.getBalance() != null) existing.setBalance(newData.getBalance());
            if (newData.getTotalPrice() != null) existing.setTotalPrice(newData.getTotalPrice());
            return repository.save(existing);
        }
        return null;
    }

    // Delete reservation
    public void deleteReservation(Long id) {
        repository.deleteById(id);
    }
}
