package com.zadice.studentRecord.Repository;

import com.zadice.studentRecord.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
     Student findByEmail(String email);
     List<Student> findByCourse(String course);
}
