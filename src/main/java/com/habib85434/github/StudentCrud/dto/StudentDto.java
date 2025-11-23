package com.habib85434.github.StudentCrud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A Data Transfer Object (DTO) representation of a student.
 * This class is used to encapsulate student data transferred between layers,
 * ensuring a clear and standardized format.
 *
 * The {@code StudentDto} class includes the student's unique identifier,
 * name, and email address.
 *
 * This DTO is commonly used in service and controller layers to avoid exposing
 * entity objects directly and to maintain separation of concerns.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;
    private String name;
    private String email;
}
