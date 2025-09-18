package com.example.complaintApi.complaint.service;

import com.example.complaintApi.complaint.dto.DtoEntrada;
import com.example.complaintApi.complaint.dto.DtoSaida;
import com.example.complaintApi.complaint.dto.StatusDto;
import com.example.complaintApi.complaint.model.Status;
import com.example.complaintApi.complaint.model.Reclamacao;
import com.example.complaintApi.complaint.repository.Repositorio;
import org.apache.el.lang.ELArithmetic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReclameService {
    @Autowired
    private Repositorio repositorio;

    private List<Reclamacao> reclamacoes = new ArrayList<>();




    public Reclamacao criarReclamcao(DtoEntrada dto){

        Reclamacao reclamacao = new Reclamacao();
        reclamacao.setDescricao(dto.getDescricao());
        reclamacao.setLocal(dto.getLocal());
        reclamacao.setStatus(Status.ABERTA);

        repositorio.save(reclamacao);
        return reclamacao;

    }
     public List<Reclamacao> listarReclamacoes(){
        return repositorio.findAll();
     }

        public Optional<Reclamacao> listarPorId(Long id){
            return repositorio.findById(id);
        }

        public void deletarReclamacao(Long id) {

                if (repositorio.existsById(id)) {
                    repositorio.deleteById(id);

                } else {
                    throw new RuntimeException("Reclamação não encontrada");
                }
        }


     public Reclamacao atualizarReclamacao(long id, DtoEntrada dto){

        if (repositorio.existsById(id)){
            Reclamacao rExistente = repositorio.findById(id).get();
            rExistente.setDescricao(dto.getDescricao());
            rExistente.setLocal(dto.getLocal());
            return repositorio.save(rExistente);

        }else {
            throw new RuntimeException("Reclamação não encontrada");
        }


     }
    public Reclamacao atualizarStatus(Long id, Status status){
        Optional<Reclamacao> optional = repositorio.findById(id);
        if(optional.isPresent()){
            Reclamacao r = optional.get();
            r.setStatus(status);
            return repositorio.save(r);
        }
        throw new RuntimeException("Reclamação não encontrada");
    }





}
