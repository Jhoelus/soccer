package com.example.soccer.shared.mapper;

import java.util.List;

public interface ComplexMapper<E, RQ, RS> {
    E toEntity(RQ dto);
    RS toDto(E entity);
    List<RS> toDtoList(List<E> entities);
}
