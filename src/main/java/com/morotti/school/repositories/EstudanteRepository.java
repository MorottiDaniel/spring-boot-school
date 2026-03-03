package com.morotti.school.repositories;

import com.morotti.school.models.EstudanteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudanteRepository extends JpaRepository<EstudanteModel,Long> {
}
