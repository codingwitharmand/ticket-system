package com.cwa.ticket.repository;

import com.cwa.ticket.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
