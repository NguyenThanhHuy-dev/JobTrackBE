package com.example.jobtrackerbe.config;

import com.example.jobtrackerbe.entity.ApplicationStatus;
import com.example.jobtrackerbe.repository.ApplicationStatusRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ApplicationStatusRepository statusRepository) {
        return args -> {
            List<String> defaultStatuses = List.of("APPLIED", "INTERVIEWING", "OFFERED", "REJECTED");

            for (String name : defaultStatuses) {
                if (statusRepository.findByStatusName(name).isEmpty()) {
                    ApplicationStatus status = new ApplicationStatus();
                    status.setStatusName(name);
                    statusRepository.save(status);
                    System.out.println("--> Đã khởi tạo trạng thái mẫu: " + name);
                }
            }
        };
    }
}