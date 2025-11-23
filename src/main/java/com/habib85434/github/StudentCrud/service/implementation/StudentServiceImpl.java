package com.habib85434.github.StudentCrud.service.implementation;

import com.habib85434.github.StudentCrud.dto.AddStudentDto;
import com.habib85434.github.StudentCrud.dto.StudentDto;
import com.habib85434.github.StudentCrud.entity.Student;
import com.habib85434.github.StudentCrud.repository.StudentRepository;
import com.habib85434.github.StudentCrud.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    /**
     * Retrieves a list of all students from the database and maps them to DTOs.
     *
     * @return a list of {@code StudentDto} objects representing all students
     */
    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students
                .stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }

    /**
     * Retrieves a student by their unique identifier.
     *
     * @param id the unique identifier of the student to be retrieved
     * @return a {@code StudentDto} object containing the details of the student
     * @throws IllegalArgumentException if no student is found with the provided ID
     */
    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Student not found with ID: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    /**
     * Creates a new student record in the system.
     * Maps the provided {@code AddStudentDto} object to a {@code Student} entity,
     * saves it to the database, and returns the saved entity mapped to a {@code StudentDto}.
     *
     * @param addStudentDto the data transfer object containing the student's name and email to be added
     * @return a {@code StudentDto} object containing the details of the newly created student
     */
    @Override
    public StudentDto createStudent(AddStudentDto addStudentDto) {
        Student newStudent = modelMapper.map(addStudentDto, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    /**
     * Deletes a student from the system based on their unique identifier.
     * If a student with the provided ID does not exist, an {@code IllegalArgumentException} is thrown.
     *
     * @param id the unique identifier of the student to be deleted
     * @throws IllegalArgumentException if no student is found with the provided ID
     */
    @Override
    public void deleteStudent(Long id) {
        if(!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student not found by id: "+id);
        }
        studentRepository.deleteById(id);
    }

    /**
     * Updates an existing student's information in the system.
     * Finds the student by their unique identifier, maps the provided {@code AddStudentDto}
     * to the existing {@code Student} entity, saves the updated entity, and returns
     * the updated details as a {@code StudentDto}.
     *
     * @param id the unique identifier of the student to be updated
     * @param addStudentDto the data transfer object containing the updated details of the student
     * @return a {@code StudentDto} object containing the updated information of the student
     * @throws IllegalArgumentException if no student is found with the provided ID
     */
    @Override
    public StudentDto updateStudent(Long id, AddStudentDto addStudentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found by id: "+id));
        modelMapper.map(addStudentDto, student);

        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found by id: "+id));

        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });
        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDto.class);
    }
}
