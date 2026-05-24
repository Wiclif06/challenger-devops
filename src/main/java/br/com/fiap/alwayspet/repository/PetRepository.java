package br.com.fiap.alwayspet.repository;

import br.com.fiap.alwayspet.model.Pet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {
    Page<Pet> findByNomeContainingIgnoreCase(String nome, Pageable pageable);
    Page<Pet> findByEspecieIgnoreCase(String especie, Pageable pageable);
}
