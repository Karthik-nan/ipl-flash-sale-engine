package com.ipl.flashsaleengine.repository;

import com.ipl.flashsaleengine.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

    User findByEmail(String email);

}