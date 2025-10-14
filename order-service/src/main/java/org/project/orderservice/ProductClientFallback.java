package org.project.orderservice;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductClientFallback implements ProductClient{

    @Override
    public List<String> getProducts() {
        return List.of("Fallback");
    }
}
