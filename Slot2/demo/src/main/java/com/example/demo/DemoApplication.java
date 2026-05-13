package com.example.demo;

import com.example.demo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.demo.service.StudentService;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	@Bean
	public CommandLineRunner demo(StudentService service) {
		return args -> {
			Student a = service.createStudent("Nguyen Van A", "a@fpt.edu.vn", 20);
			Student b = service.createStudent("Nguyen Van B", "b@fpt.edu.vn", 20);
			service.printALl();

			service.updateStudent(a.getId(), "Nguyen Van A Updated", "a.updated@fpt.edu.vn", 22);

			System.out.println("=== After Update ===");
			service.printALl();

			service.deleteStudent(b.getId());

			System.out.println("=== After Delete ===");
			service.printALl();
		};
	}

}
