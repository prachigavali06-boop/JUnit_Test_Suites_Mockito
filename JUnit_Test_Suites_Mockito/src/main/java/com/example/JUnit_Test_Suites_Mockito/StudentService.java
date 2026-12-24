package com.example.JUnit_Test_Suites_Mockito;

public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Student addStudent(Student student){
        if(student.getName()==null||student.getRollNo()<=0||student.getDepartmetn()==null||student.getName().isBlank()){
            throw  new IllegalArgumentException("Invalid student details");
        }
        return repository.save(student);
    }

    public Student getStudentById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid student ID");
        }

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
    }

    // UPDATE
    public Student updateStudent(int id,Student updatedStudent){
        Student existing=getStudentById(id);
        Student student=new Student(updatedStudent.getName(),id, updatedStudent.getDepartmetn());
    return repository.save(student);
    }


    // DELETE
    public void deleteStudent(int id) {

        Student student = getStudentById(id);

        repository.delete(student);
    }
}