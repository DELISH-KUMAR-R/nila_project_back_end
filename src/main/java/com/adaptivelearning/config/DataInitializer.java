package com.adaptivelearning.config;

import com.adaptivelearning.entity.Component;
import com.adaptivelearning.repository.ComponentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final ComponentRepository componentRepository;

    @Bean
    CommandLineRunner seedComponents() {
        return args -> {
            if (componentRepository.count() == 0) {
                componentRepository.saveAll(List.of(
                    new Component("section", "section", "📚", "Section", "A section container for content", 30),
                    new Component("group", "group", "👥", "Group", "Group sections for conditional routing", 0),
                    new Component("assessment", "assessment", "📝", "Assessment", "Quiz or test component", 20),
                    new Component("unit", "unit", "📖", "Unit", "Learning unit or module", 45),
                    new Component("start", "start", "▶️", "Start", "Entry point of the learning path", 0),
                    new Component("end", "end", "⏹️", "End", "Completion point of the learning path", 0)
                ));
            }
        };
    }
}
