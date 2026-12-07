package com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.repositories;

import com.electromove.charging.platform.u202412124.charging.infrastructure.persistence.entities.ChargingStationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for charging station persistence entities.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public interface ChargingStationPersistenceRepository extends JpaRepository<ChargingStationPersistenceEntity, Long> {
}
