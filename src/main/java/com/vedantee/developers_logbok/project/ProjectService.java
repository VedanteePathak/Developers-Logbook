package com.vedantee.developers_logbok.project;

import com.vedantee.developers_logbok.project.dto.ProjectRequestDTO;
import com.vedantee.developers_logbok.project.dto.ProjectResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Transactional
    public ProjectResponseDTO createProject(ProjectRequestDTO request) {

        Project project = new Project();
        updateProjectFields(project, request);

        Project savedProject = projectRepository.save(project);

        return mapToResponse(savedProject);
    }

    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getAllProjects() {

        return projectRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProjectResponseDTO getProjectById(Long id) {

        Project project = findProjectOrThrow(id);

        return mapToResponse(project);
    }

    @Transactional
    public ProjectResponseDTO updateProject(
            Long id,
            ProjectRequestDTO request) {

        Project project = findProjectOrThrow(id);

        updateProjectFields(project, request);

        Project updatedProject = projectRepository.save(project);

        return mapToResponse(updatedProject);
    }

    @Transactional
    public void deleteProject(Long id) {

        Project project = findProjectOrThrow(id);

        projectRepository.delete(project);
    }

    private Project findProjectOrThrow(Long id) {

        return projectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Project not found with ID: " + id
                ));
    }

    private void updateProjectFields(
            Project project,
            ProjectRequestDTO request) {

        project.setTitle(request.title());
        project.setDescription(request.description());
        project.setTechStack(request.techStack());
        project.setGithubUrl(request.githubUrl());

        if (request.status() != null && !request.status().isBlank()) {
            project.setStatus(request.status());
        }
    }

    private ProjectResponseDTO mapToResponse(Project project) {

        return new ProjectResponseDTO(
                project.getId(),
                project.getTitle(),
                project.getDescription(),
                project.getTechStack(),
                project.getGithubUrl(),
                project.getStatus(),
                project.getCreatedAt()
        );
    }
}

