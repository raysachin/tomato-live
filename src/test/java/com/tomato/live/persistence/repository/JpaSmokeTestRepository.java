package com.tomato.live.persistence.repository;

import com.tomato.live.persistence.entity.JpaSmokeTestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaSmokeTestRepository extends JpaRepository<JpaSmokeTestEntity, Long> {
}
