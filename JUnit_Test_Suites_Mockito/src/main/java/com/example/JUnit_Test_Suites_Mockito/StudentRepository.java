package com.example.JUnit_Test_Suites_Mockito;

import java.util.Optional;

public interface StudentRepository {

    Student save(Student student);

    Optional<Student> findById(int id);

    void delete(Student student);


}