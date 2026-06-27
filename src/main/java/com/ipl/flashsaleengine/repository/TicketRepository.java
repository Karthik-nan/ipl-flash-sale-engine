package com.ipl.flashsaleengine.repository;

import com.ipl.flashsaleengine.entity.TicketInventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketRepository extends JpaRepository<TicketInventory, Long> {
    Optional<TicketInventory> findByMatchId(Long matchId);
}