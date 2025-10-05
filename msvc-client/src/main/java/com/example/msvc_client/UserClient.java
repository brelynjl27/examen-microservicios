package com.example.msvc_client;

import com.example.msvc_client.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "msvc-users", url = "http://localhost:8001")
public interface UserClient {
    @GetMapping("/users")
    List<User> getUsers();
}