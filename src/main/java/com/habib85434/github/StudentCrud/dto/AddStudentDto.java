package com.habib85434.github.StudentCrud.dto;

import lombok.Data;

/**
 * A Data Transfer Object (DTO) used to encapsulate data for adding a new student.
 * This class is specifically structured for data input required during the creation
 * of a student in the system.
 *
 * The {@code AddStudentDto} class includes the student's name and email fields,
 * ensuring that only the necessary information is provided for the student creation process.
 *
 * This DTO is utilized in the service and controller layers to accept input
 * data in a consistent format, promoting a clear separation of concerns between
 * different application layers.
 */
@Data
public class AddStudentDto {
    private String name;
    private String email;
}
