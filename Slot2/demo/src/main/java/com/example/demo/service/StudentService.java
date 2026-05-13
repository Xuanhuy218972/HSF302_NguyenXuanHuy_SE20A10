package com.example.demo.service;

import com.example.demo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public Student createStudent(String name, String email, int age) {
        Student s = new Student(name, email, age);
        em.persist(s);
        System.out.println("Saved with ID = " + s.getId());
        return s;
    }

    @Transactional(readOnly = true)
    public void printALl() {
        em.createQuery("SELECT s FROM Student s", Student.class)
                .getResultList()
                .forEach(System.out::println);
    }

    @Transactional
    public void updateStudent(Long id, String name, String email, int age) {
        Student s = em.find(Student.class, id);
        if (s != null) {
            s.setFullName(name);
            s.setEmail(email);
            s.setAge(age);
            em.merge(s);
            System.out.println("Updated student with ID = " + id);
        } else {
            System.out.println("Student with ID = " + id + " not found");
        }
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student s = em.find(Student.class, id);
        if (s != null) {
            em.remove(s);
            System.out.println("Deleted student with ID = " + id);
        } else {
            System.out.println("Student with ID = " + id + " not found");
        }
    }
}
