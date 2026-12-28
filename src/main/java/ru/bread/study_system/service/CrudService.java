package ru.bread.study_system.service;

import org.springframework.data.domain.Page;
import ru.bread.study_system.dto.response.PageResponse;

public interface CrudService<ID, CREATE, UPDATE, RESPONSE> {
    RESPONSE create(CREATE request);
    RESPONSE getById(ID id);
    PageResponse<RESPONSE> getAll(int pageNo, int pageSize, String sortBy, String sortDir);
    RESPONSE update(ID id, UPDATE request);
    void delete(ID id);
}