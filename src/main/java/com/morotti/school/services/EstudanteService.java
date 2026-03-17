package com.morotti.school.services;

import com.morotti.school.models.EstudanteModel;
import com.morotti.school.repositories.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudanteService {

    @Autowired
    private EstudanteRepository estudanteRepository;

    public List<EstudanteModel> findAll(){
        return estudanteRepository.findAll();
    }
    
    public EstudanteModel buscarPorId(Long id){
        return estudanteRepository.findById(id).get();
    }

    public EstudanteModel criarEstudante(EstudanteModel estudanteModel){
        return estudanteRepository.save(estudanteModel);
    }

    public void deletarEstudante(Long id){
        estudanteRepository.deleteById(id);
    }

    public EstudanteModel atualizarEstudante(Long id, EstudanteModel estudanteModel){
        EstudanteModel estudanteModel1 = estudanteRepository.findById(id).get();
        estudanteModel1.setNome(estudanteModel.getNome());
        estudanteModel1.setEmail(estudanteModel.getEmail());
        estudanteModel1.setIdade(estudanteModel.getIdade());
        return estudanteRepository.save(estudanteModel1);
    }
}
