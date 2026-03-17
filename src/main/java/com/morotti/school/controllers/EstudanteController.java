package com.morotti.school.controllers;

import com.morotti.school.models.EstudanteModel;
import com.morotti.school.services.EstudanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    @Autowired
    private EstudanteService estudanteService;

    @GetMapping
    public ResponseEntity<List<EstudanteModel>> findAll(){
        List<EstudanteModel> requeste = estudanteService.findAll();
        return ResponseEntity.ok().body(requeste);
    }

    @PostMapping
    public ResponseEntity <EstudanteModel> criarEstudante(@RequestBody EstudanteModel estudanteModel){
        EstudanteModel requeste = estudanteService.criarEstudante(estudanteModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(estudanteModel.getId()).toUri();
        return ResponseEntity.created(uri).body(requeste) ;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarEstudante(@PathVariable Long id){
        estudanteService.deletarEstudante(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstudanteModel> buscarId(@PathVariable Long id)
    {
        EstudanteModel requeste = estudanteService.buscarPorId(id);
        return ResponseEntity.ok().body(requeste);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstudanteModel> alterarEstudante(@PathVariable Long id, @RequestBody EstudanteModel estudanteModel){
        EstudanteModel estudante = estudanteService.atualizarEstudante(id, estudanteModel);
        return ResponseEntity.ok().body(estudante);
    }



}
