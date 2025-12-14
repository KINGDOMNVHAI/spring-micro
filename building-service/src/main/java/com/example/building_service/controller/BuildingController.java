package com.example.building_service.controller;

import com.example.building_service.dto.BuildingDto;
import com.example.building_service.service.BuildingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/")
public class BuildingController {

    private final BuildingService buildingService;

    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    @GetMapping("/apartment/detail/{idApartment}")
    public BuildingDto getBuildingDetail(@PathVariable("idApartment") Integer idApartment) {
        return buildingService.getApartmentDetail(idApartment);
    }
}


