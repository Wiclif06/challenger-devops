package br.com.fiap.alwayspet.dto;

import java.time.LocalDate;

public record PetResponse(
        Long id,
        String nome,
        String especie,
        String raca,
        String tutor,
        LocalDate nascimento,
        String statusClinico
) {}
