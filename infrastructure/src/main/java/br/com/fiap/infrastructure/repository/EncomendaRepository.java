package br.com.fiap.infrastructure.repository;

import br.com.fiap.infrastructure.entity.EncomendaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EncomendaRepository extends JpaRepository<EncomendaEntity, String> {
}
