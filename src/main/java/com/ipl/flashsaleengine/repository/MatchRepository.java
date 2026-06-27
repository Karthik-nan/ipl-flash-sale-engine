package com.ipl.flashsaleengine.repository;

import com.ipl.flashsaleengine.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<Match,Long> {

}