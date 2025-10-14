package org.project.orderservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController implements Cloneable {

    private final UserClient userClient;
    private final ProductClient productClient;


    public OrderController(UserClient userClient, ProductClient productClient) {
        this.userClient = userClient;
        this.productClient = productClient;
    }

    @GetMapping
    public String getOrders() {
        List<String> users = userClient.getUsers();
        List<String> products = productClient.getProducts();

        return "Orders: Users => " + users + ", Products => " + products;
    }
}