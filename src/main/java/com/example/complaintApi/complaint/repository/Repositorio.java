package com.example.complaintApi.complaint.repository;

import com.example.complaintApi.complaint.model.Reclamacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repositorio extends JpaRepository<Reclamacao, Long> {

}
