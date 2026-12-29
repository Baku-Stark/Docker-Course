package org.core.api.infrastructure.service;

import lombok.RequiredArgsConstructor;
import org.core.api.domain.entity.CarsEntity;
import org.core.api.domain.dto.NewCarRequestDto;
import org.core.api.domain.mapper.CarsMapper;
import org.core.api.infrastructure.repository.CarsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarsService {
    private final CarsRepository carsRepository;

    public List<CarsEntity> readAllCars(){
        return carsRepository.findAll();
    }

    public CarsEntity insertNewCar(NewCarRequestDto carRequest){
        return carsRepository.save(CarsMapper.toEntity(carRequest));
    }
}
