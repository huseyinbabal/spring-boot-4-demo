package com.example.demo.client;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * Example HTTP Service Client for Spring Boot 4.0
 * This interface will be automatically implemented by Spring
 */
@HttpExchange("https://jsonplaceholder.typicode.com")
public interface ExternalApiClient {

    @GetExchange("/posts/{id}")
    Post getPost(@PathVariable Long id);

    @GetExchange("/posts")
    Post[] getAllPosts();

    record Post(Long id, Long userId, String title, String body) {}
}
