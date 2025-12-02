
package com.online.booking.controller;


import com.online.booking.model.passanger;
import com.online.booking.services.PassengerService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequestMapping("/api/passangers")
public class PassengerController {
    @Autowired
    
    private final PassengerService passangerService;
    
    public PassengerController( PassengerService passangerService){
        this.passangerService = passangerService;
    }
    
    @PostMapping
    public passanger addPassanger(@RequestBody passanger passanger){
        return passangerService.savePassanger(passanger);
    }
    
    @GetMapping("/email/{email}")
    public passanger getPassangerByEmail(@PathVariable String email){
        return passangerService.findByEmail(email);
    }
    @GetMapping
    public java.util.List<passanger> getAllPassangers(){
        return passangerService.getAllPassangers();
    }
    
}
