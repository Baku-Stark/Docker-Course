package org.core.api.domain.mapper;

import org.core.api.domain.dto.NewCarRequestDto;
import org.core.api.domain.entity.CarsEntity;

public class CarsMapper {

    public static CarsEntity toEntity(NewCarRequestDto newCarRequestDto){
        return newCarRequestDto == null
                ? null
                : CarsEntity.builder()
                    .name(newCarRequestDto.getName())
                    .color(newCarRequestDto.getColor())
                .build();
    }
}
