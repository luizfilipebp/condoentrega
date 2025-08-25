package br.com.fiap.infrastructure.mapper;

import br.com.fiap.core.model.Encomenda;
import br.com.fiap.infrastructure.dto.encomenda.EncomendaPostReqBody;
import br.com.fiap.infrastructure.entity.EncomendaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface EncomendaMapper {
    EncomendaMapper INSTANCE = Mappers.getMapper(EncomendaMapper.class);

    //Entity
    EncomendaEntity toEncomendaEntity(Encomenda encomenda);

    // Core
    Encomenda toEncomenda(EncomendaPostReqBody encomendaPostReqBody);
    Encomenda toEncomenda(EncomendaEntity encomendaEntity);
    // DTO
}