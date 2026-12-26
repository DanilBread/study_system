package ru.bread.study_system.service;

import org.springframework.data.domain.Page;

public interface CrudService<ID, CREATE, UPDATE, RESPONSE, RESPONSE_ALL> {
    RESPONSE create(CREATE request);
    RESPONSE getById(ID id);
    RESPONSE_ALL getAll(int pageNo, int pageSize, String sortBy, String sortDir);
    RESPONSE update(ID id, UPDATE request);
    void delete(ID id);
}
