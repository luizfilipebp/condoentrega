package br.com.fiap.infrastructure.repository;

import br.com.fiap.infrastructure.entity.MoradorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MoradorRepository extends JpaRepository<MoradorEntity, String> {
    List<MoradorEntity> findAllByNumeroApartamento(String numeroApartamento);
}
