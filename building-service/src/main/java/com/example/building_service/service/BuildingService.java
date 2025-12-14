package com.example.building_service.service;

import com.example.building_service.dto.BuildingDto;
import org.springframework.stereotype.Service;

@Service
public class BuildingService {

    public BuildingDto getApartmentDetail(Integer idApartment) {
        BuildingDto dto = new BuildingDto();
        dto.setIdBuilding(1);
        dto.setIdBlock(2);
        dto.setIdFloor(5);
        dto.setIdApartment(idApartment);
        return dto;
    }
}
