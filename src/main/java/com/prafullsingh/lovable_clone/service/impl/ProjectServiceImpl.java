package com.prafullsingh.lovable_clone.service.impl;

import com.prafullsingh.lovable_clone.dto.project.ProjectRequest;
import com.prafullsingh.lovable_clone.dto.project.ProjectResponse;
import com.prafullsingh.lovable_clone.dto.project.ProjectSummaryResponse;
import com.prafullsingh.lovable_clone.entity.Project;
import com.prafullsingh.lovable_clone.entity.ProjectMember;
import com.prafullsingh.lovable_clone.entity.ProjectMemberId;
import com.prafullsingh.lovable_clone.entity.User;
import com.prafullsingh.lovable_clone.enums.ProjectRole;
import com.prafullsingh.lovable_clone.error.ResourceNotFoundException;
import com.prafullsingh.lovable_clone.mapper.ProjectMapper;
import com.prafullsingh.lovable_clone.repository.ProjectMemberRepository;
import com.prafullsingh.lovable_clone.repository.ProjectRepository;
import com.prafullsingh.lovable_clone.repository.UserRepository;
import com.prafullsingh.lovable_clone.security.AuthUtil;
import com.prafullsingh.lovable_clone.service.ProjectService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@Transactional //to make all the controller transactional;
public class ProjectServiceImpl implements ProjectService {

    ProjectRepository projectRepository;
    UserRepository userRepository;
    ProjectMapper projectMapper;
    ProjectMemberRepository projectMemberRepository;
    AuthUtil authUtil;

    @Override
    public ProjectResponse createProject(ProjectRequest request) {
        Long userId = authUtil.getCurrentUserId();

//        User owner = userRepository.findById(userId).orElseThrow(
//                () -> new ResourceNotFoundException("User", userId.toString())
//        );

        User owner = userRepository.getReferenceById(userId);

        Project project = Project.builder()
                .name(request.name())
                .isPublic(false)
                .build();
        project = projectRepository.save(project);

        ProjectMemberId projectMemberId = new ProjectMemberId(project.getId(), owner.getId());
        ProjectMember projectMember = ProjectMember.builder()
                .id(projectMemberId)
                .role(ProjectRole.OWNER)
                .user(owner)
                .acceptedAt(Instant.now())
                .invitedAt(Instant.now())
                .project(project)
                .build();
        projectMemberRepository.save(projectMember);

        return projectMapper.toProjectResponse(project);
    }

    @Override
    public List<ProjectSummaryResponse> getUserProjects() {
        Long userId = authUtil.getCurrentUserId();
        return projectRepository.findAllAccessibleByUserId(userId)
                .stream()
//                .peek(p-> System.out.println(p.getUpdatedAt())) // logging
                .map(projectMapper::toProjectSummaryResponse) //.map(project -> projectMapper.toProjectSummaryResponse(project))
                .collect(Collectors.toList());
    }

    @Override
    @PreAuthorize("@security.canViewProject(#id)")
    public ProjectResponse getUserProjectById(Long id) {
        Long userId = authUtil.getCurrentUserId();
        Project project = getAccessibleProjectById(id,userId);
        return projectMapper.toProjectResponse(project);
    }


    @Override
    @PreAuthorize("@security.canEditProject(#projectId)")
    public ProjectResponse updateProject(Long id, ProjectRequest request) {
        Long userId = authUtil.getCurrentUserId();

        Project project = getAccessibleProjectById(id,userId);

        project.setName(request.name());
        project = projectRepository.save(project);

        return projectMapper.toProjectResponse(project);
    }

    @Override
    @PreAuthorize("@security.canDeleteProject(#id)")
    public void softDelete(Long id) {
        Long userId = authUtil.getCurrentUserId();

        Project project = getAccessibleProjectById(id,userId);

        project.setDeletedAt(Instant.now());
    }

//    INTERNAL FUNCTIONS
    public Project getAccessibleProjectById(Long projectId, Long userId){
        return projectRepository.findAccessibleProjectById(projectId,userId).orElseThrow(()->new ResourceNotFoundException("Project",projectId.toString()));
    }
}
