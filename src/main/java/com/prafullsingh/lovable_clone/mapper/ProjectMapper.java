package com.prafullsingh.lovable_clone.mapper;

import com.prafullsingh.lovable_clone.dto.project.ProjectResponse;
import com.prafullsingh.lovable_clone.dto.project.ProjectSummaryResponse;
import com.prafullsingh.lovable_clone.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);

    @Mapping(target = "projectName", source = "name")
    ProjectSummaryResponse toProjectSummaryResponse(Project project);
}
