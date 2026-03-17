package com.morotti.school.repositories;

import com.morotti.school.models.EstudanteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Controller;

@Controller
public interface EstudanteRepository extends JpaRepository<EstudanteModel,Long> {
}
