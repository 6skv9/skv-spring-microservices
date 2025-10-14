package org.project.orderservice;

import org.project.authlib.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/public")
public class TokenController {

    @Autowired
    JwtUtil jwtUtil;

    @GetMapping
    public String token() {

        return jwtUtil.generateToken("abc");
    }
}