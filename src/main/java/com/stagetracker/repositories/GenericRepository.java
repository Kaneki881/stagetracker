package com.stagetracker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface GenericRepository<T, ID> extends JpaRepository<T, ID> {
    // JpaRepository already provides all these methods:
    // - findById(ID id) -> returns Optional<T>
    // - findAll() -> returns List<T>
    // - save(T entity) -> for both insert and update
    // - delete(T entity)
    // - deleteById(ID id)
    // Plus many more useful methods!
}