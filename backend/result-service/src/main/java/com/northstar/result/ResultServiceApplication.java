package com.northstar.result;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@SpringBootApplication @EnableFeignClients
public class ResultServiceApplication { 
    public static void main(String[] args){SpringApplication.run(ResultServiceApplication.class,args);}
    
    @Bean
    public CommandLineRunner seedResults(ResultRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                // ==========================================
                // STUDENT 1 (Alice Johnson) - 5 SEMESTERS
                // ==========================================
                // Sem 1 (5 Registered)
                repo.save(new Result(1L, 1, "Mathematics I", 36, 54, "REGISTERED"));
                repo.save(new Result(1L, 1, "Physics", 34, 52, "REGISTERED"));
                repo.save(new Result(1L, 1, "Basic Electrical Engg", 35, 53, "REGISTERED"));
                repo.save(new Result(1L, 1, "Computer Programming", 38, 56, "REGISTERED"));
                repo.save(new Result(1L, 1, "Technical English", 40, 55, "REGISTERED"));

                // Sem 2 (5 Registered)
                repo.save(new Result(1L, 2, "Mathematics II", 35, 50, "REGISTERED"));
                repo.save(new Result(1L, 2, "Chemistry", 32, 48, "REGISTERED"));
                repo.save(new Result(1L, 2, "Data Structures", 38, 54, "REGISTERED"));
                repo.save(new Result(1L, 2, "Digital Electronics", 36, 52, "REGISTERED"));
                repo.save(new Result(1L, 2, "Environmental Science", 39, 57, "REGISTERED"));

                // Sem 3 (5 Registered)
                repo.save(new Result(1L, 3, "Discrete Mathematics", 34, 48, "REGISTERED"));
                repo.save(new Result(1L, 3, "Algorithms Design", 37, 53, "REGISTERED"));
                repo.save(new Result(1L, 3, "Object Oriented Prog", 36, 51, "REGISTERED"));
                repo.save(new Result(1L, 3, "Database Systems", 39, 55, "REGISTERED"));
                repo.save(new Result(1L, 3, "Computer Architecture", 35, 50, "REGISTERED"));

                // Sem 4 (4 Registered, 1 Unregistered)
                repo.save(new Result(1L, 4, "Operating Systems", 35, 51, "REGISTERED"));
                repo.save(new Result(1L, 4, "Software Engineering", 36, 52, "REGISTERED"));
                repo.save(new Result(1L, 4, "Computer Networks", 34, 49, "REGISTERED"));
                repo.save(new Result(1L, 4, "Theory of Computation", 33, 47, "REGISTERED"));
                repo.save(new Result(1L, 4, "Web Technologies Lab", 0, 0, "NOT_REGISTERED"));

                // Sem 5 (3 Registered, 2 Unregistered)
                repo.save(new Result(1L, 5, "Artificial Intelligence", 38, 54, "REGISTERED"));
                repo.save(new Result(1L, 5, "Machine Learning", 36, 51, "REGISTERED"));
                repo.save(new Result(1L, 5, "Compiler Design", 35, 49, "REGISTERED"));
                repo.save(new Result(1L, 5, "Cloud Computing Elective", 0, 0, "NOT_REGISTERED"));
                repo.save(new Result(1L, 5, "Cyber Security Workshop", 0, 0, "NOT_REGISTERED"));


                // ==========================================
                // STUDENT 2 (Bob Smith) - 3 SEMESTERS
                // ==========================================
                // Sem 1 (5 Registered)
                repo.save(new Result(2L, 1, "Mathematics I", 28, 42, "REGISTERED"));
                repo.save(new Result(2L, 1, "Physics", 30, 45, "REGISTERED"));
                repo.save(new Result(2L, 1, "Basic Electrical Engg", 25, 40, "REGISTERED"));
                repo.save(new Result(2L, 1, "Computer Programming", 32, 48, "REGISTERED"));
                repo.save(new Result(2L, 1, "Technical English", 35, 50, "REGISTERED"));

                // Sem 2 (4 Registered, 1 Unregistered)
                repo.save(new Result(2L, 2, "Mathematics II", 26, 40, "REGISTERED"));
                repo.save(new Result(2L, 2, "Chemistry", 29, 43, "REGISTERED"));
                repo.save(new Result(2L, 2, "Data Structures", 31, 46, "REGISTERED"));
                repo.save(new Result(2L, 2, "Digital Electronics", 30, 44, "REGISTERED"));
                repo.save(new Result(2L, 2, "Environmental Science", 0, 0, "NOT_REGISTERED"));

                // Sem 3 (3 Registered, 2 Unregistered)
                repo.save(new Result(2L, 3, "Discrete Mathematics", 27, 41, "REGISTERED"));
                repo.save(new Result(2L, 3, "Algorithms Design", 30, 44, "REGISTERED"));
                repo.save(new Result(2L, 3, "Object Oriented Prog", 28, 42, "REGISTERED"));
                repo.save(new Result(2L, 3, "Database Systems", 0, 0, "NOT_REGISTERED"));
                repo.save(new Result(2L, 3, "Computer Architecture", 0, 0, "NOT_REGISTERED"));


                // ==========================================
                // STUDENT 3 (Charlie Brown) - 3 SEMESTERS
                // ==========================================
                // Sem 1
                repo.save(new Result(3L, 1, "Mathematics I", 32, 48, "REGISTERED"));
                repo.save(new Result(3L, 1, "Physics", 30, 44, "REGISTERED"));
                repo.save(new Result(3L, 1, "Basic Electrical Engg", 29, 43, "REGISTERED"));
                repo.save(new Result(3L, 1, "Computer Programming", 34, 50, "REGISTERED"));
                repo.save(new Result(3L, 1, "Technical English", 36, 52, "REGISTERED"));

                // Sem 2
                repo.save(new Result(3L, 2, "Mathematics II", 31, 46, "REGISTERED"));
                repo.save(new Result(3L, 2, "Chemistry", 33, 47, "REGISTERED"));
                repo.save(new Result(3L, 2, "Data Structures", 35, 50, "REGISTERED"));
                repo.save(new Result(3L, 2, "Digital Electronics", 32, 48, "REGISTERED"));
                repo.save(new Result(3L, 2, "Environmental Science", 34, 49, "REGISTERED"));

                // Sem 3 (4 Registered, 1 Unregistered)
                repo.save(new Result(3L, 3, "Discrete Mathematics", 30, 44, "REGISTERED"));
                repo.save(new Result(3L, 3, "Algorithms Design", 32, 46, "REGISTERED"));
                repo.save(new Result(3L, 3, "Object Oriented Prog", 33, 47, "REGISTERED"));
                repo.save(new Result(3L, 3, "Database Systems", 31, 45, "REGISTERED"));
                repo.save(new Result(3L, 3, "Computer Architecture", 0, 0, "NOT_REGISTERED"));


                // ==========================================
                // STUDENT 4 (David Lee) - 3 SEMESTERS
                // ==========================================
                // Sem 1
                repo.save(new Result(4L, 1, "Mathematics I", 30, 45, "REGISTERED"));
                repo.save(new Result(4L, 1, "Physics", 31, 46, "REGISTERED"));
                repo.save(new Result(4L, 1, "Basic Electrical Engg", 28, 42, "REGISTERED"));
                repo.save(new Result(4L, 1, "Computer Programming", 33, 48, "REGISTERED"));
                repo.save(new Result(4L, 1, "Technical English", 35, 51, "REGISTERED"));

                // Sem 2
                repo.save(new Result(4L, 2, "Mathematics II", 29, 43, "REGISTERED"));
                repo.save(new Result(4L, 2, "Chemistry", 30, 45, "REGISTERED"));
                repo.save(new Result(4L, 2, "Data Structures", 32, 47, "REGISTERED"));
                repo.save(new Result(4L, 2, "Digital Electronics", 31, 46, "REGISTERED"));
                repo.save(new Result(4L, 2, "Environmental Science", 0, 0, "NOT_REGISTERED"));

                // Sem 3
                repo.save(new Result(4L, 3, "Discrete Mathematics", 28, 42, "REGISTERED"));
                repo.save(new Result(4L, 3, "Algorithms Design", 29, 44, "REGISTERED"));
                repo.save(new Result(4L, 3, "Object Oriented Prog", 31, 45, "REGISTERED"));
                repo.save(new Result(4L, 3, "Database Systems", 30, 43, "REGISTERED"));
                repo.save(new Result(4L, 3, "Computer Architecture", 0, 0, "NOT_REGISTERED"));


                // ==========================================
                // REMAINING STUDENTS (Emma Davis & Frank Wright) - 2 SEMESTERS EACH
                // ==========================================
                // Student 5 (Emma Davis) - Sem 1 & Sem 2
                repo.save(new Result(5L, 1, "Mathematics I", 35, 50, "REGISTERED"));
                repo.save(new Result(5L, 1, "Physics", 34, 49, "REGISTERED"));
                repo.save(new Result(5L, 1, "Basic Electrical Engg", 33, 48, "REGISTERED"));
                repo.save(new Result(5L, 1, "Computer Programming", 37, 53, "REGISTERED"));
                repo.save(new Result(5L, 1, "Technical English", 38, 54, "REGISTERED"));

                repo.save(new Result(5L, 2, "Mathematics II", 32, 46, "REGISTERED"));
                repo.save(new Result(5L, 2, "Chemistry", 33, 47, "REGISTERED"));
                repo.save(new Result(5L, 2, "Data Structures", 35, 51, "REGISTERED"));
                repo.save(new Result(5L, 2, "Digital Electronics", 34, 49, "REGISTERED"));
                repo.save(new Result(5L, 2, "Environmental Science", 0, 0, "NOT_REGISTERED"));

                // Student 6 (Frank Wright) - Sem 1 & Sem 2
                repo.save(new Result(6L, 1, "Mathematics I", 29, 43, "REGISTERED"));
                repo.save(new Result(6L, 1, "Physics", 28, 42, "REGISTERED"));
                repo.save(new Result(6L, 1, "Basic Electrical Engg", 27, 41, "REGISTERED"));
                repo.save(new Result(6L, 1, "Computer Programming", 30, 45, "REGISTERED"));
                repo.save(new Result(6L, 1, "Technical English", 32, 47, "REGISTERED"));

                repo.save(new Result(6L, 2, "Mathematics II", 26, 40, "REGISTERED"));
                repo.save(new Result(6L, 2, "Chemistry", 27, 41, "REGISTERED"));
                repo.save(new Result(6L, 2, "Data Structures", 28, 42, "REGISTERED"));
                repo.save(new Result(6L, 2, "Digital Electronics", 0, 0, "NOT_REGISTERED"));
                repo.save(new Result(6L, 2, "Environmental Science", 0, 0, "NOT_REGISTERED"));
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
