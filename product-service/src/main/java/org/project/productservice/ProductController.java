package org.project.productservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class ProductController {

    @Value("${server.port}")
    private String myValue;

    @GetMapping("/products")
    public List<String> getProducts() {
        return List.of("Laptop", "Phone", "Headphones",myValue);
    }
}