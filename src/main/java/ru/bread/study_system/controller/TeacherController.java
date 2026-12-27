package ru.bread.study_system.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.bread.study_system.dto.request.CreateTeacherRequest;
import ru.bread.study_system.dto.response.TeacherResponse;
import ru.bread.study_system.dto.response.TeachersResponse;
import ru.bread.study_system.service.impl.TeacherService;
import ru.bread.study_system.utils.AppConstants;

import java.net.URI;

@RestController
@RequestMapping("api/v1/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping()
    public ResponseEntity<TeachersResponse> getTeachers(
            @RequestParam(value = "pageNo", defaultValue = AppConstants.DEFAULT_PAGE_NUMBER,
                required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.DEFAULT_PAGE_SIZE,
                required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.DEFAULT_SORT_BY,
                required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.DEFAULT_SORT_DIRECTION,
                required = false) String sortDir
    ) {
        TeachersResponse response = teacherService.getAll(pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.status(200).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherResponse> getTeacher(@PathVariable Long id) {
        return ResponseEntity.status(200).body(teacherService.getById(id));
    }

    @PostMapping("/save_teacher")
    public ResponseEntity<TeacherResponse> save(@Valid @RequestBody CreateTeacherRequest request) {
        TeacherResponse response = teacherService.create(request);
        URI location = URI.create("/api/v1/teachers/" + response.teacherDto().id());
        return ResponseEntity.status(201).location(location).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody CreateTeacherRequest request) {
        return ResponseEntity.status(200).body(teacherService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TeachersResponse> delete(@PathVariable Long id) {
        teacherService.delete(id);
        return ResponseEntity.status(204).build();
    }
}
