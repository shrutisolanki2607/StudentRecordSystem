package com.zadice.studentRecord.Service;

import com.zadice.studentRecord.Repository.StudentRepo;
import com.zadice.studentRecord.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    public  List<Student>getAllStudents(){
        return studentRepo.findAll();
    }


    public  Student getStudentById(int id){
        return studentRepo.findById(id).orElse(null);
    }

    public Student createStudent(Student student){
        return studentRepo.save(student);
    }

    public Student updateStudent(int id, Student student){
      Student newStud = studentRepo.findById(id).orElse(null);
      newStud.setName(student.getName());
      newStud.setEmail(student.getEmail());
      newStud.setCourse(student.getCourse());
      newStud.setAge(student.getAge());
      return studentRepo.save(newStud);
    }

    public void deleteById(int id){
        studentRepo.deleteById(id);
    }
}
