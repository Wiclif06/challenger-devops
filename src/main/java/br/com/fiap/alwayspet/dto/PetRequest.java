package br.com.fiap.alwayspet.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record PetRequest(
        @NotBlank @Size(min = 2, max = 80) String nome,
        @NotBlank String especie,
        @NotBlank String raca,
        @NotBlank String tutor,
        @PastOrPresent LocalDate nascimento,
        @NotBlank String statusClinico
) {}
