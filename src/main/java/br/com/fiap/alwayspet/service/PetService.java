package br.com.fiap.alwayspet.service;

import br.com.fiap.alwayspet.dto.PetRequest;
import br.com.fiap.alwayspet.dto.PetResponse;
import br.com.fiap.alwayspet.exception.ResourceNotFoundException;
import br.com.fiap.alwayspet.model.Pet;
import br.com.fiap.alwayspet.repository.PetRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class PetService {

    private final PetRepository repository;

    public PetService(PetRepository repository) {
        this.repository = repository;
    }

    public Page<PetResponse> listar(String nome, String especie, Pageable pageable) {
        Page<Pet> pets;

        if (nome != null && !nome.isBlank()) {
            pets = repository.findByNomeContainingIgnoreCase(nome, pageable);
        } else if (especie != null && !especie.isBlank()) {
            pets = repository.findByEspecieIgnoreCase(especie, pageable);
        } else {
            pets = repository.findAll(pageable);
        }

        return pets.map(this::toResponse);
    }

    @Cacheable("petPorId")
    public PetResponse buscarPorId(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado."));
    }

    public PetResponse criar(PetRequest request) {
        Pet pet = new Pet(
                request.nome(),
                request.especie(),
                request.raca(),
                request.tutor(),
                request.nascimento(),
                request.statusClinico()
        );
        return toResponse(repository.save(pet));
    }

    public PetResponse atualizar(Long id, PetRequest request) {
        Pet pet = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado."));

        pet.setNome(request.nome());
        pet.setEspecie(request.especie());
        pet.setRaca(request.raca());
        pet.setTutor(request.tutor());
        pet.setNascimento(request.nascimento());
        pet.setStatusClinico(request.statusClinico());

        return toResponse(repository.save(pet));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Pet não encontrado.");
        }
        repository.deleteById(id);
    }

    private PetResponse toResponse(Pet pet) {
        return new PetResponse(
                pet.getId(),
                pet.getNome(),
                pet.getEspecie(),
                pet.getRaca(),
                pet.getTutor(),
                pet.getNascimento(),
                pet.getStatusClinico()
        );
    }
}
