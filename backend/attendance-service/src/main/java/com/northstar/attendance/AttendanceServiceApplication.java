package com.northstar.attendance;

import java.time.LocalDate;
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
public class AttendanceServiceApplication { 
    public static void main(String[] args){SpringApplication.run(AttendanceServiceApplication.class,args);}
    
    @Bean
    public CommandLineRunner seedAttendance(AttendanceRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                LocalDate today = LocalDate.now();

                // ============================================================
                // Student 1 (Alice Johnson): 10 Working Days (9 Present, 1 Absent = 90.0% -> ELIGIBLE)
                // ============================================================
                for (int i = 9; i >= 1; i--) {
                    repo.save(new Attendance(1L, today.minusDays(i), Attendance.Status.PRESENT));
                }
                repo.save(new Attendance(1L, today, Attendance.Status.ABSENT));

                // ============================================================
                // Student 2 (Bob Smith): 10 Working Days (8 Present, 2 Absent = 80.0% -> CONDONATION 75-85%)
                // ============================================================
                for (int i = 9; i >= 2; i--) {
                    repo.save(new Attendance(2L, today.minusDays(i), Attendance.Status.PRESENT));
                }
                repo.save(new Attendance(2L, today.minusDays(1), Attendance.Status.ABSENT));
                repo.save(new Attendance(2L, today, Attendance.Status.ABSENT));

                // ============================================================
                // Student 3 (Charlie Brown): 8 Working Days (0 Present, 8 ABSENT = 0.0% -> DETAINED <75%)
                // ============================================================
                for (int i = 7; i >= 0; i--) {
                    repo.save(new Attendance(3L, today.minusDays(i), Attendance.Status.ABSENT));
                }

                // ============================================================
                // Student 4 (David Lee): 8 Working Days (5 Present, 3 ABSENT = 62.5% -> DETAINED <75%)
                // ============================================================
                for (int i = 7; i >= 3; i--) {
                    repo.save(new Attendance(4L, today.minusDays(i), Attendance.Status.PRESENT));
                }
                for (int i = 2; i >= 0; i--) {
                    repo.save(new Attendance(4L, today.minusDays(i), Attendance.Status.ABSENT));
                }

                // ============================================================
                // Student 5 (Emma Davis): 10 Working Days (10 Present, 0 Absent = 100.0% -> ELIGIBLE)
                // ============================================================
                for (int i = 9; i >= 0; i--) {
                    repo.save(new Attendance(5L, today.minusDays(i), Attendance.Status.PRESENT));
                }

                // ============================================================
                // Student 6 (Frank Wright): 8 Working Days (0 Present, 8 ABSENT = 0.0% -> DETAINED <75%)
                // ============================================================
                for (int i = 7; i >= 0; i--) {
                    repo.save(new Attendance(6L, today.minusDays(i), Attendance.Status.ABSENT));
                }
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
