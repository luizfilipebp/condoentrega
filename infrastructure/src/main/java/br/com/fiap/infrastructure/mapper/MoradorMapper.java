package br.com.fiap.infrastructure.mapper;

import br.com.fiap.core.model.Morador;
import br.com.fiap.infrastructure.dto.morador.MoradorGetRespBody;
import br.com.fiap.infrastructure.dto.morador.MoradorPatchRespBody;
import br.com.fiap.infrastructure.dto.morador.MoradorPostReqBody;
import br.com.fiap.infrastructure.entity.MoradorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface MoradorMapper {
    MoradorMapper INSTANCE = Mappers.getMapper(MoradorMapper.class);

    //Entity
    MoradorEntity toMoradorEntity(Morador morador);

    // Core
    Morador toMorador(MoradorPostReqBody moradorPostReqBody);

    Morador toMorador(MoradorEntity moradorPostReqBody);

    // DTO
    MoradorGetRespBody toMoradorGetRespBody(Morador morador);

    MoradorPatchRespBody toMoradorPatchRespBody(Morador morador);
}