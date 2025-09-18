package com.example.complaintApi.complaint.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DtoSaida {

    private Long id;
    private String descricao;
    private String local;
    private String status;

}
