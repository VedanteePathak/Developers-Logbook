
package com.vedantee.developers_logbok.learning;

import com.vedantee.developers_logbok.learning.DTO.LearningEntryRequest;
import com.vedantee.developers_logbok.learning.DTO.LearningEntryResponse;
import com.vedantee.developers_logbok.project.Project;
import com.vedantee.developers_logbok.project.ProjectRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LearningEntryService {

    private final LearningEntryRepository learningEntryRepository;
    private final ProjectRepository projectRepository;

    public LearningEntryService(
            LearningEntryRepository learningEntryRepository,
            ProjectRepository projectRepository) {
        this.learningEntryRepository = learningEntryRepository;
        this.projectRepository = projectRepository;
    }

    @Transactional
    public LearningEntryResponse createLearningEntry(
            LearningEntryRequest request) {

        Project project = findProjectOrThrow(request.projectId());

        LearningEntry entry = new LearningEntry();
        updateEntryFields(entry, request);
        entry.setProject(project);

        LearningEntry savedEntry =
                learningEntryRepository.save(entry);

        return mapToResponse(savedEntry);
    }

    @Transactional(readOnly = true)
    public List<LearningEntryResponse> getAllLearningEntries() {

        return learningEntryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<LearningEntryResponse> getEntriesByProjectId(
            Long projectId) {

        // Verify that the project exists.
        findProjectOrThrow(projectId);

        return learningEntryRepository.findByProjectId(projectId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public LearningEntryResponse getLearningEntryById(Long id) {

        LearningEntry entry = findEntryOrThrow(id);
        return mapToResponse(entry);
    }

    @Transactional
    public LearningEntryResponse updateLearningEntry(
            Long id,
            LearningEntryRequest request) {

        LearningEntry entry = findEntryOrThrow(id);
        Project project = findProjectOrThrow(request.projectId());

        updateEntryFields(entry, request);
        entry.setProject(project);

        LearningEntry updatedEntry =
                learningEntryRepository.save(entry);

        return mapToResponse(updatedEntry);
    }

    @Transactional
    public void deleteLearningEntry(Long id) {

        LearningEntry entry = findEntryOrThrow(id);
        learningEntryRepository.delete(entry);
    }

    private Project findProjectOrThrow(Long projectId) {

        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Project not found with ID: " + projectId
                ));
    }

    private LearningEntry findEntryOrThrow(Long id) {

        return learningEntryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Learning entry not found with ID: " + id
                ));
    }

    private void updateEntryFields(
            LearningEntry entry,
            LearningEntryRequest request) {

        entry.setTitle(request.title());
        entry.setTopic(request.topic());
        entry.setLearned(request.learned());
        entry.setDifficulties(request.difficulties());
        entry.setNextSteps(request.nextSteps());
        entry.setLearningDate(request.learningDate());
    }

    private LearningEntryResponse mapToResponse(
            LearningEntry entry) {

        return new LearningEntryResponse(
                entry.getId(),
                entry.getTitle(),
                entry.getTopic(),
                entry.getLearned(),
                entry.getDifficulties(),
                entry.getNextSteps(),
                entry.getLearningDate(),
                entry.getCreatedAt(),
                entry.getProject().getId(),
                entry.getProject().getTitle()
        );
    }
}
