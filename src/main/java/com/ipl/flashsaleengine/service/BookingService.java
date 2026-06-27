package com.ipl.flashsaleengine.service;

import com.ipl.flashsaleengine.entity.*;
import com.ipl.flashsaleengine.enums.BookingStatus;
import com.ipl.flashsaleengine.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final MatchRepository matchRepository;
    private final UserRepository userRepository;
    private final TicketRepository ticketInventoryRepository;

    public BookingService(BookingRepository bookingRepository,
                          MatchRepository matchRepository,
                          UserRepository userRepository,
                          TicketRepository ticketInventoryRepository) {

        this.bookingRepository = bookingRepository;
        this.matchRepository = matchRepository;
        this.userRepository = userRepository;
        this.ticketInventoryRepository = ticketInventoryRepository;
    }
      @Transactional
    public String bookTicket(Long userId, Long matchId, int quantity) {

        // 1. Fetch user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Fetch match
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new RuntimeException("Match not found"));

        // 3. Fetch inventory
        TicketInventory inventory = ticketInventoryRepository.findByMatchId(matchId)
                .orElseThrow(() -> new RuntimeException("Inventory not found"));



        // 4. Check availability
        if (inventory.getAvailableSeats() < quantity) {
            return "FAILED - Not enough seats";
        }

        // 5. Reduce seats
        inventory.setAvailableSeats(inventory.getAvailableSeats() - quantity);
        ticketInventoryRepository.save(inventory);

        // 6. Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setMatch(match);
        booking.setQuantity(quantity);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setBookedAt(LocalDateTime.now());

        bookingRepository.save(booking);

        return "BOOKING SUCCESSFUL";
    }
}