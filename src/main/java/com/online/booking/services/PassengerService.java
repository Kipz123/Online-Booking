
package com.online.booking.services;

import com.online.booking.model.passanger;
import com.online.booking.repository.PassengerRepo;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service


public class PassengerService {
    
    @Autowired
    private final PassengerRepo passangerRepo;
    
    public  PassengerService(PassengerRepo passangerRepo){
        this.passangerRepo = passangerRepo;
    }
    
    public passanger savePassanger(passanger Passanger){
        return passangerRepo.save(Passanger);
    }
    
    public passanger findByEmail(String email){
        return passangerRepo.findByEmail(email);
    }
    
    public passanger findById(Long id){
        return passangerRepo.findById(id).orElseThrow(()->new RuntimeException("Passanger not found"));
    }
    public List<passanger> getAllPassangers(){
        return passangerRepo.findAll();
    }
           
}
