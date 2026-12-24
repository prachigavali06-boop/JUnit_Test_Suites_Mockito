
package com.example.JUnit_Test_Suites_Mockito;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    // CREATE
    @Test
    void testAddStudent() {

        Student student = new Student( "Prachi", 101,"IT");

        when(repository.save(student)).thenReturn(student);

        Student result = service.addStudent(student);

        assertEquals("Prachi", result.getName());
        assertEquals(101, result.getRollNo());

        verify(repository).save(student);
    }

    // READ
    @Test
    void testGetStudentById() {

        Student student = new Student( "Prachi",101, "IT");

        when(repository.findById(101))
                .thenReturn(Optional.of(student));

        Student result = service.getStudentById(101);

        assertEquals("Prachi", result.getName());

        verify(repository).findById(101);
    }

    // UPDATE
    @Test
    void testUpdateStudent() {

        Student existing = new Student( "Prachi",101, "IT");
        Student updated = new Student( "Prachi Gavali", 101,"Computer");

        when(repository.findById(101))
                .thenReturn(Optional.of(existing));

        when(repository.save(any(Student.class)))
                .thenReturn(updated);

        Student result = service.updateStudent(101, updated);

        assertEquals("Prachi Gavali", result.getName());
        assertEquals("Computer", result.getDepartmetn());

        verify(repository).findById(101);
        verify(repository).save(any(Student.class));
    }

    // DELETE
    @Test
    void testDeleteStudent() {

        Student student = new Student("Prachi",101, "IT");

        when(repository.findById(101))
                .thenReturn(Optional.of(student));

        service.deleteStudent(101);

        verify(repository).delete(student);
    }

    // INVALID INPUT
    @Test
    void testInvalidStudentId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.getStudentById(-1)
        );

        verifyNoInteractions(repository);
    }

    // STUDENT NOT FOUND
    @Test
    void testStudentNotFound() {

        when(repository.findById(999))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> service.getStudentById(999)
        );

        verify(repository).findById(999);
    }

    // INVALID STUDENT DETAILS
    @Test
    void testInvalidStudentDetails() {

        Student student = new Student("", 101,"IT");

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addStudent(student)
        );

        verifyNoInteractions(repository);
    }
}
