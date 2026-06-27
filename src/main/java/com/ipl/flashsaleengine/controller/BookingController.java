package com.ipl.flashsaleengine.controller;

import com.ipl.flashsaleengine.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/book")
    public ResponseEntity<String> bookTicket(
            @RequestParam Long userId,
            @RequestParam Long matchId,
            @RequestParam int quantity
    ) {
        return ResponseEntity.ok(
                bookingService.bookTicket(userId, matchId, quantity)
        );
    }

    // 🔥 TEST ENDPOINT (IMPORTANT)
    @GetMapping("/test")
    public String test() {
        return "Booking Controller Working!";
    }
}