package com.studentManagement.crudOperations.controller;


import com.studentManagement.crudOperations.entity.Student;
import com.studentManagement.crudOperations.service.studentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")

public class studentController {

    private final studentService StudentService;

    public studentController(studentService StudentService){
        this.StudentService=StudentService;

    }

  // adding student
    @PostMapping
 public ResponseEntity<Student> createStudent(@RequestBody Student Student ){
 Student createStudent= StudentService.createStudent(Student);
  return new ResponseEntity<>(createStudent, HttpStatus.CREATED);
}

// now lets fetch students , all students


    @GetMapping
    public ResponseEntity<List<Student>> getStudents(){
     List<Student> students= StudentService.getAllStudents();
     return ResponseEntity.ok(students);
    }
    // now lts get student by id
    @GetMapping("/{id}")
    public ResponseEntity<Student>getStudentById(@PathVariable Long id){
     Student student=  StudentService.getStudentById(id);
     return ResponseEntity.ok(student);
    }

    // now lets  update student
    @PutMapping ("/{id}")
    public  ResponseEntity< Student>  updateStudent(@PathVariable Long id, @RequestBody Student student ){
  Student updatedStudent   =  StudentService.updateStudent(id, student);
  return ResponseEntity.ok(updatedStudent);
    }

// now lets delete the student by id

    @DeleteMapping("/{id}")
    public  ResponseEntity<String> deleteById(@PathVariable Long id){
         StudentService.deleteStudentById(id);
         return ResponseEntity.ok("student deleted ");
    }



}
