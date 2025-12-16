package com.prafullsingh.lovable_clone.service.impl;

import com.prafullsingh.lovable_clone.dto.member.InviteMemberRequest;
import com.prafullsingh.lovable_clone.dto.member.MemberResponse;
import com.prafullsingh.lovable_clone.dto.member.UpdateMemberRoleRequest;
import com.prafullsingh.lovable_clone.entity.Project;
import com.prafullsingh.lovable_clone.entity.ProjectMember;
import com.prafullsingh.lovable_clone.entity.ProjectMemberId;
import com.prafullsingh.lovable_clone.entity.User;
import com.prafullsingh.lovable_clone.error.ResourceNotFoundException;
import com.prafullsingh.lovable_clone.mapper.ProjectMemberMapper;
import com.prafullsingh.lovable_clone.repository.ProjectMemberRepository;
import com.prafullsingh.lovable_clone.repository.ProjectRepository;
import com.prafullsingh.lovable_clone.repository.UserRepository;
import com.prafullsingh.lovable_clone.service.ProjectMemberService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Transactional
public class ProjectMemberServiceImpl implements ProjectMemberService {
    ProjectMemberRepository projectMemberRepository;
    ProjectMemberMapper projectMemberMapper;
    ProjectRepository projectRepository;
    UserRepository userRepository;

    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);

        List<MemberResponse> memberResponseList = new ArrayList<>();
        memberResponseList.add(projectMemberMapper.toProjectMemberResponseFromOwner(project.getOwner()));

        memberResponseList.addAll(projectMemberRepository.findByIdProjectId(projectId).stream()
                .map(projectMemberMapper::toProjectMemberResponseFromMember)
                .toList());

        return memberResponseList;
    }

    @Override
    public MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);

        if (!project.getOwner().getId().equals(userId))
            throw new RuntimeException("Access denied");

        User invitee = userRepository.findByEmail(request.email()).orElseThrow();
        if (invitee.getEmail().equals(project.getOwner().getEmail()))
            throw new RuntimeException("Can not invite yourself");

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, invitee.getId());
        if (projectMemberRepository.existsById(projectMemberId))
            throw new RuntimeException("Already invited");

        ProjectMember member = ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(invitee)
                .role(request.role())
                .invitedAt(Instant.now())
                .build();

        projectMemberRepository.save(member);

        return projectMemberMapper.toProjectMemberResponseFromMember(member);
    }

    @Override
    public MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);

        if (!project.getOwner().getId().equals(userId))
            throw new RuntimeException("Access denied");

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        ProjectMember projectMember = projectMemberRepository.findById(projectMemberId).orElseThrow();

        projectMember.setRole(request.role());
        projectMemberRepository.save(projectMember);

        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public void removeProjectMember(Long projectId, Long memberId, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);
        if (project.getOwner().getId().equals(userId))
            throw new RuntimeException("Access denied");

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        if (!projectMemberRepository.existsById(projectMemberId))
            throw new RuntimeException("Member not  found in the project");

        projectMemberRepository.deleteById(projectMemberId);
    }

    //    Internal Function
    public Project getAccessibleProjectById(Long projectId, Long userId) {
        return projectRepository.findAccessibleProjectById(projectId, userId).orElseThrow(() -> new ResourceNotFoundException("Project", projectId.toString()));
    }
}
