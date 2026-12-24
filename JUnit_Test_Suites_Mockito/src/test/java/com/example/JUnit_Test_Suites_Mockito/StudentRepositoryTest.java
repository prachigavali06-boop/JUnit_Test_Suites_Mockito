
package com.example.JUnit_Test_Suites_Mockito;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentRepositoryTest {

    @Mock
    private StudentRepository repository;

    @Test
    void testSaveStudent() {

        Student student = new Student("Prachi", 101,"IT");

        when(repository.save(student)).thenReturn(student);

        Student result = repository.save(student);

        assertEquals(101, result.getRollNo());
        assertEquals("Prachi", result.getName());

        verify(repository).save(student);
    }

    @Test
    void testFindStudentById() {

        Student student = new Student( "Prachi",101, "IT");

        when(repository.findById(101))
                .thenReturn(Optional.of(student));

        Optional<Student> result = repository.findById(101);

        assertTrue(result.isPresent());
        assertEquals("Prachi", result.get().getName());

        verify(repository).findById(101);
    }

    @Test
    void testStudentNotFound() {

        when(repository.findById(999))
                .thenReturn(Optional.empty());

        Optional<Student> result = repository.findById(999);

        assertFalse(result.isPresent());

        verify(repository).findById(999);
    }

    @Test
    void testDeleteStudent() {

        Student student = new Student("Prachi", 101,"IT");

        repository.delete(student);

        verify(repository).delete(student);
    }
}
