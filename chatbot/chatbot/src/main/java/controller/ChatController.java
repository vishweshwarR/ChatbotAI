package com.example.chatbot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private static final List<Intent> INTENTS = List.of(
            new Intent(List.of("hello", "hi", "hey", "good morning", "good afternoon", "good evening"),
                    "Hello! I can help with Java, Spring Boot, AI, projects, resumes, and learning roadmaps."),

            new Intent(List.of("who are you", "what are you", "about you"),
                    "I am a simple Java Spring Boot chatbot. I answer by matching your message with useful topics and giving short guidance."),

            new Intent(List.of("help", "commands", "topics", "what can you do"),
                    "You can ask me about Java, Spring Boot, AI, project ideas, resume tips, interview preparation, or a learning roadmap."),

            new Intent(List.of("java", "core java", "oops", "object oriented"),
                    "Java is a strong backend language. Focus on OOP, collections, exceptions, streams, JDBC, REST APIs, and writing clean reusable code."),

            new Intent(List.of("spring", "spring boot", "rest api", "api"),
                    "Spring Boot helps you build production-ready Java apps quickly. Learn controllers, services, repositories, dependency injection, validation, REST APIs, and database integration."),

            new Intent(List.of("ai", "artificial intelligence", "machine learning", "ml"),
                    "AI lets software learn patterns and make decisions. Start with Python basics, data preprocessing, supervised learning, model evaluation, and small real-world projects."),

            new Intent(List.of("project", "projects", "mini project", "final year project", "idea"),
                    "Good project ideas: AI chatbot, student management system, resume analyzer, fake news detector, expense tracker, portfolio website, or Spring Boot REST API with MySQL."),

            new Intent(List.of("resume", "cv"),
                    "For a strong resume, add clear project titles, tech stack, GitHub links, measurable results, internships, certifications, and skills grouped by category."),

            new Intent(List.of("interview", "placement", "job"),
                    "For interviews, prepare Java basics, OOP, DBMS, SQL, Spring Boot, REST APIs, Git, one strong project explanation, and common HR questions."),

            new Intent(List.of("roadmap", "learn", "study plan", "how to start"),
                    "A good roadmap: learn Java basics, OOP, collections, SQL, HTML/CSS/JS basics, Spring Boot, REST APIs, Git, then build and deploy 2-3 complete projects."),

            new Intent(List.of("database", "dbms", "sql", "mysql"),
                    "For databases, learn tables, keys, joins, normalization, indexes, transactions, and how to connect MySQL with Spring Boot using JPA."),

            new Intent(List.of("html", "css", "javascript", "frontend", "ui"),
                    "For frontend, focus on semantic HTML, responsive CSS, basic JavaScript, forms, fetch API, accessibility, and clean layouts."),

            new Intent(List.of("thanks", "thank you", "thankyou"),
                    "You're welcome. Ask another question whenever you want.")
    );

    @GetMapping
    public String chat(@RequestParam(defaultValue = "") String message) {
        String cleanMessage = normalize(message);

        if (cleanMessage.isBlank()) {
            return "Please type a message. You can ask about Java, Spring Boot, AI, projects, or resume tips.";
        }

        for (Intent intent : INTENTS) {
            if (intent.matches(cleanMessage)) {
                return intent.response();
            }
        }

        return smartFallback(cleanMessage);
    }

    private String normalize(String message) {
        return message
                .toLowerCase()
                .replaceAll("[^a-z0-9+#. ]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    private String smartFallback(String message) {
        Map<String, String> suggestions = Map.of(
                "code", "I can help explain coding topics. Try asking: 'Explain Java OOP' or 'How to build a Spring Boot API?'",
                "error", "Share the exact error message and the file name. I can help you find the cause and fix it.",
                "build", "If you want to build something, ask for a project idea, tech stack, or step-by-step plan.",
                "skill", "For skills, focus on Java, SQL, Git, Spring Boot, REST APIs, and one frontend framework after your basics are strong."
        );

        for (Map.Entry<String, String> suggestion : suggestions.entrySet()) {
            if (message.contains(suggestion.getKey())) {
                return suggestion.getValue();
            }
        }

        return "I do not know that yet. Try asking about Java, Spring Boot, AI, projects, resume, interview, SQL, or roadmap.";
    }

    private record Intent(List<String> keywords, String response) {
        boolean matches(String message) {
            return keywords.stream().anyMatch(message::contains);
        }
    }
}
