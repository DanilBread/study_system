package ru.bread.study_system.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.bread.study_system.dto.request.CreateStudyGroupRequest;
import ru.bread.study_system.dto.response.PageResponse;
import ru.bread.study_system.dto.response.StudyGroupDto;
import ru.bread.study_system.service.impl.StudyGroupService;
import ru.bread.study_system.utils.AppConstants;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/study_group")
@RequiredArgsConstructor
public class StudyGroupController {

    private final StudyGroupService studyGroupService;

    @GetMapping()
    public ResponseEntity<PageResponse<StudyGroupDto>> getStudyGroups(
            @RequestParam(value = "pageNo", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER,
                    required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.DEFAULT_PAGE_SIZE,
                    required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.DEFAULT_SORT_BY,
                    required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.DEFAULT_SORT_DIRECTION,
                    required = false) String sortDir
    ) {
        PageResponse<StudyGroupDto> response = studyGroupService.getAll(pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.status(200).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudyGroupDto> getGroup(@PathVariable Long id) {
        return ResponseEntity.status(200).body(studyGroupService.getById(id));
    }

    @PostMapping("/save_study_group")
    public ResponseEntity<StudyGroupDto> save(@Valid @RequestBody CreateStudyGroupRequest request) {
        StudyGroupDto response = studyGroupService.create(request);
        URI location = URI.create("/api/v1/study_groups/" + response.id());
        return ResponseEntity.status(201).location(location).body(response);
    }


}
