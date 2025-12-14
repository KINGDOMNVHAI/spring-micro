package com.example.user_service.service;

import com.example.user_service.client.ApartmentClient;
import com.example.user_service.dto.UserDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    private final RestTemplate restTemplate;

    public UserService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public UserDto getUserDetail(Integer idUser) {
        Integer idApartment = 502;
        UserDto dto = new UserDto();
        dto.setIdUser(idUser);
        dto.setName("Hai");
        dto.setAge(32);
        dto.setIdApartment(idApartment);

        String url = "http://localhost:8090/api/v1/apartment/detail/" + idApartment;
        ApartmentClient apartmentDto = restTemplate.getForObject(url, ApartmentClient.class);
        dto.setApartment(apartmentDto);
        return dto;
    }
}
