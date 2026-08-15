package com.studentManagement.crudOperations.service;

import com.studentManagement.crudOperations.entity.Student;
import com.studentManagement.crudOperations.repository.studentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class studentService {

    private final studentRepository StudentRepository;

    public studentService(studentRepository studentRepository) {
        StudentRepository = studentRepository;
    }

    public  Student createStudent(Student student ){
     return StudentRepository.save(student);

   }


  public  Student getStudentById(Long id ){
        return StudentRepository.findById(id).orElseThrow(()->new RuntimeException(" student not found with id "+id));

   }
   public List<Student> getAllStudents(){
        return StudentRepository.findAll();
   }

     void deleteStudent(Long id){

        Student existingStudent=StudentRepository.findById(id).orElseThrow(()->new RuntimeException("student not found "));

        StudentRepository.delete(existingStudent);
    }


     public Student updateStudent(Long id, Student studentdetails){

        Student foundStudent = StudentRepository.findById(id).orElseThrow(()->new RuntimeException("student not found"));
        foundStudent.setName(studentdetails.getName());
        foundStudent.setAge(studentdetails.getAge());
        foundStudent.setEmail(studentdetails.getEmail());
        return StudentRepository.save(foundStudent);
     }

 public void deleteStudentById(Long id){

        Student existingStudent= StudentRepository.findById(id).orElseThrow(()->new RuntimeException("student not found " +id));
        StudentRepository.delete(existingStudent);
 }
}
