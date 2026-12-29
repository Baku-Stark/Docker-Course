package org.core.api.infrastructure.repository;

import org.core.api.domain.entity.CarsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CarsRepository extends JpaRepository<CarsEntity, UUID> {

}
