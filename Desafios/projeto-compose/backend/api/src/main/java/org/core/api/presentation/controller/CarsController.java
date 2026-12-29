package org.core.api.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.core.api.domain.dto.NewCarRequestDto;
import org.core.api.domain.entity.CarsEntity;
import org.core.api.infrastructure.service.CarsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cars")
@Tag(name = "Cars management", description = "Endpoint for users to perform actions related to cars")
public class CarsController {
    private final CarsService carsService;

    @GetMapping("/")
    @Operation(
            summary = "Getting cars",
            description = "Getting all cars in database.")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Success"),
                    @ApiResponse(responseCode = "500", description = "Internal server error")
            })
    public ResponseEntity<List<CarsEntity>> getAllCars(){return ResponseEntity.ok(carsService.readAllCars());}

    @PostMapping("/new_car")
    @Operation(
            summary = "Insert cars",
            description = "Getting all cars in database.")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "New Car Created"),
                    @ApiResponse(responseCode = "500", description = "Internal server error")
            })
    public ResponseEntity<CarsEntity> postNewCar(
            @Valid @RequestBody NewCarRequestDto newCarRequestDto) {
        return ResponseEntity.status(201).body(carsService.insertNewCar(newCarRequestDto));
    }
}