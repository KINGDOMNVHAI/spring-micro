package com.example.user_service.dto;

import com.example.user_service.client.ApartmentClient;
import lombok.Data;

@Data
public class UserDto {
    private Integer idUser;
    private String name;
    private Integer age;
    private Integer idApartment;
    private ApartmentClient apartment;
}
