package com.studentManagement.crudOperations.repository;

import com.studentManagement.crudOperations.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface studentRepository  extends JpaRepository<Student,Long> {



}
