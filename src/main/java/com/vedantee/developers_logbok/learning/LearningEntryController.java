
package com.vedantee.developers_logbok.learning;

import com.vedantee.developers_logbok.learning.DTO.LearningEntryRequest;
import com.vedantee.developers_logbok.learning.DTO.LearningEntryResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/learning-entries")
public class LearningEntryController {

    private final LearningEntryService learningEntryService;

    public LearningEntryController(
            LearningEntryService learningEntryService) {
        this.learningEntryService = learningEntryService;
    }

    @PostMapping
    public ResponseEntity<LearningEntryResponse> createLearningEntry(
            @Valid @RequestBody LearningEntryRequest request) {

        LearningEntryResponse response =
                learningEntryService.createLearningEntry(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<LearningEntryResponse>> getAllLearningEntries() {

        return ResponseEntity.ok(
                learningEntryService.getAllLearningEntries()
        );
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<LearningEntryResponse>> getEntriesByProjectId(
            @PathVariable Long projectId) {

        return ResponseEntity.ok(
                learningEntryService.getEntriesByProjectId(projectId)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<LearningEntryResponse> getLearningEntryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                learningEntryService.getLearningEntryById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<LearningEntryResponse> updateLearningEntry(
            @PathVariable Long id,
            @Valid @RequestBody LearningEntryRequest request) {

        return ResponseEntity.ok(
                learningEntryService.updateLearningEntry(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLearningEntry(
            @PathVariable Long id) {

        learningEntryService.deleteLearningEntry(id);

        return ResponseEntity.noContent().build();
    }
}
