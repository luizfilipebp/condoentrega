package br.com.fiap.infrastructure.repository;

import br.com.fiap.infrastructure.entity.FuncionarioEntity;
import br.com.fiap.infrastructure.entity.MoradorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends JpaRepository<FuncionarioEntity, String> {
}
