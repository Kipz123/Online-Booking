package com.online.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PassangerResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
}
