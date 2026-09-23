package com.northstar.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@SpringBootApplication
public class StudentServiceApplication { 
    public static void main(String[] args){ SpringApplication.run(StudentServiceApplication.class,args); }
    
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public CommandLineRunner seedStudents(StudentRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                // 1 Person with 5 Semesters
                repo.save(new Student("Alice Johnson", "Class 10", "A", "2008-05-15", "Female", "alice@edupulse.edu", "+1 (555) 019-2831", "100 Academy Campus Dr", "2025-2026"));
                
                // 3 Persons with 3 Semesters
                repo.save(new Student("Bob Smith", "Class 10", "B", "2008-08-20", "Male", "bob@edupulse.edu", "+1 (555) 019-2832", "102 Academy Campus Dr", "2025-2026"));
                repo.save(new Student("Charlie Brown", "Class 9", "A", "2009-02-10", "Male", "charlie@edupulse.edu", "+1 (555) 019-2833", "104 Academy Campus Dr", "2025-2026"));
                repo.save(new Student("David Lee", "Class 9", "B", "2009-04-12", "Male", "david@edupulse.edu", "+1 (555) 019-2834", "106 Academy Campus Dr", "2025-2026"));
                
                // Remaining Persons with 2 Semesters
                repo.save(new Student("Emma Davis", "Class 8", "A", "2010-06-18", "Female", "emma@edupulse.edu", "+1 (555) 019-2835", "108 Academy Campus Dr", "2025-2026"));
                repo.save(new Student("Frank Wright", "Class 8", "B", "2010-11-05", "Male", "frank@edupulse.edu", "+1 (555) 019-2836", "110 Academy Campus Dr", "2025-2026"));
            }
        };
    }

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
            .components(new Components().addSecuritySchemes("Bearer Authentication", 
                new SecurityScheme().type(SecurityScheme.Type.HTTP).bearerFormat("JWT").scheme("bearer")));
    }
}
