package com.example.banque_service.controllers;

import lombok.Data;
import com.example.banque_service.entities.TypeTransaction;

import java.util.Date;

@Data
public class TransactionRequest {
    private Long compteId;
    private double montant;
    private Date date;
    private TypeTransaction type;
}
