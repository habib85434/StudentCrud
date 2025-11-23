package com.habib85434.github.StudentCrud.service;

import com.habib85434.github.StudentCrud.dto.AddStudentDto;
import com.habib85434.github.StudentCrud.dto.StudentDto;

import java.util.List;
import java.util.Map;

/**
 * The StudentService interface defines the contract for managing student data.
 * It provides methods for retrieving all students and retrieving a specific student by their unique identifier.
 */
public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createStudent(AddStudentDto addStudentDto);

    void deleteStudent(Long id);

    StudentDto updateStudent(Long id, AddStudentDto addStudentDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
