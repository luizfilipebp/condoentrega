package br.com.fiap.infrastructure.mapper;

import br.com.fiap.core.model.Funcionario;
import br.com.fiap.infrastructure.dto.funcionario.FuncionarioGetRespBody;
import br.com.fiap.infrastructure.dto.funcionario.FuncionarioPatchReqBody;
import br.com.fiap.infrastructure.dto.funcionario.FuncionarioPatchRespBody;
import br.com.fiap.infrastructure.dto.funcionario.FuncionarioPostReqBody;
import br.com.fiap.infrastructure.entity.FuncionarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface FuncionarioMapper {
    FuncionarioMapper INSTANCE = Mappers.getMapper(FuncionarioMapper.class);

    //Entity
    FuncionarioEntity toFuncionarioEntity(Funcionario funcionario);

    // Core
    Funcionario toFuncionario(FuncionarioEntity funcionarioEntity);
    Funcionario toFuncionario(FuncionarioPostReqBody funcionarioPostReqBody);
    Funcionario toFuncionario(FuncionarioPatchReqBody funcionarioPostReqBody);

    // DTO
    FuncionarioGetRespBody toFuncionarioGetRespBody(Funcionario funcionario);
    FuncionarioPatchRespBody toFuncionarioPatchRespBody(Funcionario funcionario);
}