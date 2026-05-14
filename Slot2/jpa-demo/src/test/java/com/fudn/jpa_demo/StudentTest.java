package com.fudn.jpa_demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.fudn.jpa_demo.entity.Student;
import com.fudn.jpa_demo.service.StudentService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@SpringBootTest
@Transactional
public class StudentTest {


    @Autowired
    private StudentService studentService;

    @PersistenceContext
    private EntityManager entityManager;


    @Test
    public void testCreateAndRetrieveStudentFromDatabase() {
        // Tạo student mới
        studentService.createStudent("Test Student", "test@fpt.edu.vn", 25);
        entityManager.flush();
        entityManager.clear();

        // Lấy student với ID = 1 từ database
        Student retrievedStudent = entityManager.find(Student.class, 3L);

        assertNotNull(retrievedStudent, "Student should exist in database");
        assertEquals(3L, retrievedStudent.getId());
        assertEquals("Test Student", retrievedStudent.getFullName());
        assertEquals("test@fpt.edu.vn", retrievedStudent.getEmail());
        assertEquals(25, retrievedStudent.getAge());
    }
    @Test
    void testDeleteStudent_Success() {
        // Tạo student
        studentService.createStudent("Test Delete", "delete@fpt.edu.vn", 20);
        entityManager.flush();

        // Xóa student
        studentService.deleteStudent(1L);
        entityManager.flush();
        entityManager.clear();

        // Verify student đã bị xóa
        Student deletedStudent = entityManager.find(Student.class, 1L);
        assertNull(deletedStudent);
    }

    @Test
    void testDeleteStudent_NotFound() {
        // Test xóa student không tồn tại
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            studentService.deleteStudent(999L);
        });

        assertEquals("Student not found with id: 999", exception.getMessage());
    }

    @Test
    void testGetStudentById_Success() {
        studentService.createStudent("Read Test", "read@fpt.edu.vn", 22);
        entityManager.flush();
        entityManager.clear();

        Student found = studentService.getStudentById(1L);

        assertNotNull(found);
        assertEquals("Read Test", found.getFullName());
        assertEquals("read@fpt.edu.vn", found.getEmail());
        assertEquals(22, found.getAge());
    }

    @Test
    void testGetStudentById_NotFound() {
        Student notFound = studentService.getStudentById(999L);
        assertNull(notFound);
    }

    @Test
    void testUpdateStudent_Success() {
        studentService.createStudent("Original Name", "original@fpt.edu.vn", 20);
        entityManager.flush();
        entityManager.clear();

        studentService.updateStudent(1L, "Updated Name", "updated@fpt.edu.vn", 25);
        entityManager.flush();
        entityManager.clear();

        Student updated = studentService.getStudentById(1L);
        assertNotNull(updated);
        assertEquals("Updated Name", updated.getFullName());
        assertEquals("updated@fpt.edu.vn", updated.getEmail());
        assertEquals(25, updated.getAge());
    }

    @Test
    void testUpdateStudent_NotFound() {
        studentService.updateStudent(999L, "No Name", "no@fpt.edu.vn", 99);
        entityManager.flush();
        entityManager.clear();

        Student notFound = studentService.getStudentById(999L);
        assertNull(notFound);
    }
}

