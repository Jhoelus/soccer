package com.example.soccer.modules.teams.mapper;

import com.example.soccer.modules.teams.dto.TeamDto;
import com.example.soccer.modules.teams.entity.TeamEntity;
import com.example.soccer.shared.mapper.BaseMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeamMapper extends BaseMapper<TeamDto, TeamEntity> {

}
