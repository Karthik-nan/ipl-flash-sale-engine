package com.ipl.flashsaleengine;

import com.ipl.flashsaleengine.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootTest
public class BookingConcurrencyTest {

    @Autowired
    private BookingService bookingService;

    @Test
    void simulateFlashSale() throws Exception {

        int users = 100;

        ExecutorService executor =
                Executors.newFixedThreadPool(20);

        CountDownLatch latch =
                new CountDownLatch(users);

        for (int i = 1; i <= users; i++) {

            int userId = i;

            executor.submit(() -> {

                try {

                    System.out.println(
                            bookingService.bookTicket(
                                    (long) userId,
                                    1L,
                                    1
                            )
                    );

                } catch (Exception e) {

                    System.out.println(
                            "FAILED -> " +
                                    e.getMessage()
                    );

                } finally {

                    latch.countDown();
                }

            });
        }

        latch.await();

        executor.shutdown();

        System.out.println("TEST COMPLETED");
    }
}