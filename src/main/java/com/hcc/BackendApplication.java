package com.hcc;

import com.hcc.entities.Assignment;
import com.hcc.enums.AssignmentStatusEnum;
import com.hcc.repositories.AssignmentRepository;
import com.hcc.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	@Bean
	CommandLineRunner seedData(UserRepository userRepository,
							   AssignmentRepository assignmentRepository,
							   PasswordEncoder passwordEncoder) {
		return args -> {
			userRepository.findAll().forEach(user -> {
				String password = user.getPassword();
				if (password != null && !password.isEmpty() && !password.startsWith("$2a$")) {
					user.setPassword(passwordEncoder.encode(password));
					userRepository.save(user);
					System.out.println("Encoded password for: " + user.getUsername());
				}
			});


			if (assignmentRepository.count() == 0) {
				userRepository.findByUsername("jason").ifPresent(user -> {

					Assignment a1 = new Assignment();
					a1.setNumber(1);
					a1.setStatus(AssignmentStatusEnum.IN_REVIEW); // Corrected
					a1.setTitle("Math Homework");
					a1.setBranch("main");
					a1.setGithubUrl("https://github.com/jason/math");
					a1.setReviewVideoUrl("https://youtube.com/demo1");
					a1.setUser(user);
					assignmentRepository.save(a1);

					Assignment a2 = new Assignment();
					a2.setNumber(2);
					a2.setStatus(AssignmentStatusEnum.NEEDS_SUBMISSION); // Corrected
					a2.setTitle("Science Project");
					a2.setBranch("main");
					a2.setGithubUrl("https://github.com/jason/science");
					a2.setReviewVideoUrl("https://youtube.com/demo2");
					a2.setUser(user);
					assignmentRepository.save(a2);

					Assignment a3 = new Assignment();
					a3.setNumber(3);
					a3.setStatus(AssignmentStatusEnum.COMPLETE); // Corrected
					a3.setTitle("History Essay");
					a3.setBranch("main");
					a3.setGithubUrl("https://github.com/jason/history");
					a3.setReviewVideoUrl("https://youtube.com/demo3");
					a3.setUser(user);
					assignmentRepository.save(a3);

					System.out.println("Demo assignments successfully seeded!");
				});
			}
		};
	}
}