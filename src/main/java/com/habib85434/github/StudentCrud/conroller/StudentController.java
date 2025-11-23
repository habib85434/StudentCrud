package com.habib85434.github.StudentCrud.conroller;

import com.habib85434.github.StudentCrud.dto.AddStudentDto;
import com.habib85434.github.StudentCrud.dto.StudentDto;
import com.habib85434.github.StudentCrud.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;


    /**
     * Retrieves a list of all students.
     *
     * @return a ResponseEntity containing a list of StudentDto objects representing all the students
     */
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents() {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents()) ;
    }

    /**
     * Retrieves a specific student by their unique identifier.
     *
     * @param id the unique identifier of the student to be retrieved
     * @return a ResponseEntity containing the StudentDto object representing the student,
     *         along with an HTTP status of OK
     */
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id)) ;
    }

    /**
     * Creates a new student in the system and returns the created student's details.
     *
     * @param addStudentDto the data transfer object containing the information required to create a new student
     * @return a ResponseEntity containing the StudentDto object representing the newly created student,
     *         along with an HTTP status of CREATED
     */
    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@RequestBody AddStudentDto addStudentDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(addStudentDto));
    }

    /**
     * Deletes a student from the system based on the provided unique identifier.
     *
     * @param id the unique identifier of the student to be deleted
     * @return a ResponseEntity with no content and an HTTP status of NO_CONTENT
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
       return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    /**
     * Updates the details of an existing student based on the provided unique identifier.
     *
     * @param id the unique identifier of the student to be updated
     * @param addStudentDto the data transfer object containing the updated information for the student
     * @return a ResponseEntity containing the updated StudentDto object representing the student
     */
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,
                                                    @RequestBody AddStudentDto addStudentDto) {
        return ResponseEntity.ok(studentService.updateStudent(id, addStudentDto));
    }

    /**
     * Updates specific fields of an existing student based on the provided unique identifier.
     *
     * @param id the unique identifier of the student to be updated
     * @param updates a map containing the fields to update and their new values
     * @return a ResponseEntity containing the updated StudentDto object representing the student
     */
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id,
                                                           @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));
    }
}
