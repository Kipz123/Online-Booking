
package com.online.booking.repository;

import com.online.booking.model.passanger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface PassengerRepo extends JpaRepository<passanger, Long> {
    
    passanger findByEmail(String email);
    passanger findByPhone(String phone);
    
}
