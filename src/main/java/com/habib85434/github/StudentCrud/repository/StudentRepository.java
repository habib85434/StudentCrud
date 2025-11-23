package com.habib85434.github.StudentCrud.repository;

import com.habib85434.github.StudentCrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing {@code Student} entities.
 *
 * Extends {@code JpaRepository} to provide CRUD operations, pagination, and sorting capabilities
 * for the {@code Student} entity. This interface allows interaction with the database without
 * requiring implementation of data access logic.
 *
 * Annotations used:
 * - {@code @Repository}: Marks this interface as a Spring Data repository, indicating
 *   its role in the persistence layer.
 *
 * Methods inherited from {@code JpaRepository}:
 * - Standard CRUD operations such as {@code save()}, {@code findById()}, {@code findAll()}, {@code deleteById()}, etc.
 * - Methods for pagination and sorting.
 * - Custom method definitions are supported by naming conventions or query annotations.
 *
 * This interface is primarily used in the service layer for data access and manipulation related
 * to the {@code Student} entity.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
