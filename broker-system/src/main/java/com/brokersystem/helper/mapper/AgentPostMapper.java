package com.brokersystem.helper.mapper;

import com.brokersystem.dto.response.agent.AgentPostResponse;
import com.brokersystem.entity.agent.AgentPost;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface AgentPostMapper {

    @Mapping(source = "user.name", target = "postedByName")
    @Mapping(source = "agentPost", target = "locationDisplay", qualifiedByName = "formatLocation")
    AgentPostResponse toResponse(AgentPost agentPost);

    @Named("formatLocation")
    default String formatLocation(AgentPost agentPost) {
        if (agentPost.getLocation() == null) {
            return "";
        }
        return agentPost.getLocation().getAreaName() + ", " + agentPost.getLocation().getCityName();
    }
}
