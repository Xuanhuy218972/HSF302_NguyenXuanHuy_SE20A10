package com.example.demo;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
public class StudentServiceTest {

    @Autowired private StudentService service;
    @Autowired private EntityManager em;

    @Test
    public void testCreateStudent() {
        Student created = service.createStudent("Nguyen Van A", "a@fpt.edu.vn", 20);
        Long id = created.getId();

        em.flush();
        em.clear();

        Student found = em.find(Student.class, id);
        assertNotNull(found);
        assertEquals("Nguyen Van A", found.getFullName());
        assertEquals("a@fpt.edu.vn", found.getEmail());
        assertEquals(20, found.getAge());
    }

    @Test
    public void testUpdateStudent() {
        Student created = service.createStudent("Nguyen Van A", "a@fpt.edu.vn", 20);
        Long id = created.getId();

        em.flush();
        em.clear();

        service.updateStudent(id, "Test User Updated", "test.updated@test.com", 22);

        em.flush();
        em.clear();

        Student updated = em.find(Student.class, id);
        assertEquals("Test User Updated", updated.getFullName());
        assertEquals("test.updated@test.com", updated.getEmail());
        assertEquals(22, updated.getAge());
    }

    @Test
    public void testDeleteSuccess() {
        Student created = service.createStudent("Nguyen Van A", "a@fpt.edu.vn", 20);
        Long id = created.getId();

        em.flush();
        em.clear();

        assertNotNull(em.find(Student.class, id));

        service.deleteStudent(id);

        em.flush();
        em.clear();

        assertNull(em.find(Student.class, id));
    }
}
