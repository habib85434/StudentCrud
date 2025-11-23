package com.habib85434.github.StudentCrud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a student entity in the system.
 * This class is mapped to a database table using JPA annotations and includes properties
 * for the student's unique identifier, name, and email.
 *
 * The {@code Student} entity is used across various layers of the application,
 * including the service and repository layers, to handle student-related operations.
 *
 * Annotations used:
 * - {@code @Entity}: Specifies that this class is a JPA entity.
 * - {@code @Getter} and {@code @Setter}: Automatically generates getter and setter
 *   methods for all fields using Lombok.
 * - {@code @Id} and {@code @GeneratedValue}: Indicate that the {@code id} field is
 *   the primary key, with its values automatically generated using the specified
 *   strategy.
 */
@Entity
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
}
