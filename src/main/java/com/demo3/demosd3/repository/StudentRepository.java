package com.demo3.demosd3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.demo3.demosd3.enitity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}