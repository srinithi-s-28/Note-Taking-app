package com.notesapp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotesApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotesApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("📝 Note Taking Application Started!");
        System.out.println("========================================");
        System.out.println("🌐 Application URL: http://localhost:8080");
        System.out.println("📚 API Documentation: http://localhost:8080/api");
        System.out.println("========================================\n");
}
}

