package br.com.fiap.alwayspet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_pet")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do pet é obrigatório")
    @Size(min = 2, max = 80)
    private String nome;

    @NotBlank(message = "A espécie é obrigatória")
    private String especie;

    @NotBlank(message = "A raça é obrigatória")
    private String raca;

    @NotBlank(message = "O nome do tutor é obrigatório")
    private String tutor;

    @PastOrPresent(message = "A data de nascimento não pode estar no futuro")
    private LocalDate nascimento;

    @NotBlank(message = "O status clínico é obrigatório")
    private String statusClinico;

    public Pet() {}

    public Pet(String nome, String especie, String raca, String tutor, LocalDate nascimento, String statusClinico) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.tutor = tutor;
        this.nascimento = nascimento;
        this.statusClinico = statusClinico;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public String getRaca() { return raca; }
    public String getTutor() { return tutor; }
    public LocalDate getNascimento() { return nascimento; }
    public String getStatusClinico() { return statusClinico; }

    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setRaca(String raca) { this.raca = raca; }
    public void setTutor(String tutor) { this.tutor = tutor; }
    public void setNascimento(LocalDate nascimento) { this.nascimento = nascimento; }
    public void setStatusClinico(String statusClinico) { this.statusClinico = statusClinico; }
}
