package com.example.complaintApi.complaint.controller;

import com.example.complaintApi.complaint.dto.DtoEntrada;
import com.example.complaintApi.complaint.dto.StatusDto;
import com.example.complaintApi.complaint.model.Reclamacao;
import com.example.complaintApi.complaint.model.Status;
import com.example.complaintApi.complaint.service.ReclameService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reclamacoes")
public class ReclamacaoController {

    @Autowired
    private ReclameService service;

    @GetMapping
    public List<Reclamacao> listarTodas(){
        return service.listarReclamacoes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reclamacao> listarPorId(@PathVariable Long id){
        return service.listarPorId(id).map(ResponseEntity ::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Reclamacao salvarReclamacao(@RequestBody DtoEntrada dto){
        return service.criarReclamcao(dto);
    }

    @PutMapping("/{id}")
    public  Reclamacao atualizarReclamacao(@PathVariable Long id, @RequestBody DtoEntrada dto){
        return service.atualizarReclamacao(id,dto);
    }
    @PutMapping("/status/{id}")
    public Reclamacao atulizarStatus(@PathVariable Long id, @RequestBody StatusDto dto){
        return service.atualizarStatus(id,dto.getStatus());
    }

    @DeleteMapping("/{id}")
    public void deletarReclamacao(@PathVariable Long id){
        service.deletarReclamacao(id);
    }

}
