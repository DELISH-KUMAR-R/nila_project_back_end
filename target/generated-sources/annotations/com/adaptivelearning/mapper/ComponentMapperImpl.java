package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.ComponentDTO;
import com.adaptivelearning.entity.Component;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-29T09:49:25+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@org.springframework.stereotype.Component
public class ComponentMapperImpl implements ComponentMapper {

    @Override
    public ComponentDTO toDTO(Component component) {
        if ( component == null ) {
            return null;
        }

        ComponentDTO componentDTO = new ComponentDTO();

        componentDTO.setId( component.getId() );
        componentDTO.setTitle( component.getTitle() );
        componentDTO.setType( component.getType() );

        return componentDTO;
    }
}
