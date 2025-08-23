package br.com.fiap.infrastructure.repository;

import br.com.fiap.infrastructure.entity.MoradorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MoradorRepository extends JpaRepository<MoradorEntity, String> {
}
