
package com.example.JUnit_Test_Suites_Mockito;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        StudentRepositoryTest.class,
        StudentServiceTest.class
})
public class StudentServiceTestSuite {
}
