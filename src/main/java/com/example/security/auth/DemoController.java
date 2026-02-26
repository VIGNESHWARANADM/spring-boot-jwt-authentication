package com.example.security.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/demo-controller")
public class DemoController {


    @GetMapping
    public ResponseEntity<String> sayHello(
            @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.ok("Hello From Secured endpoint");
    }


}
