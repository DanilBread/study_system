package ru.bread.study_system.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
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
    public ResponseEntity<StudyGroupDto> create(@Valid @RequestBody CreateStudyGroupRequest request) {
        StudyGroupDto response = studyGroupService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.status(201).location(location).body(response);
    }


}
