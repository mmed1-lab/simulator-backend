package com.mmed.cloud.monitoring.web;

import com.mmed.cloud.monitoring.dto.LoginDTO;
import com.mmed.cloud.monitoring.dto.RestApiResponse;
import com.mmed.cloud.monitoring.service.AuthenticationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeRestController {

    private final AuthenticationService service;

    public HomeRestController(AuthenticationService service) {
        this.service = service;
    }

    @GetMapping("/")
    public ResponseEntity<?> home() {
        return ResponseEntity.status(HttpStatus.OK).body(
                new RestApiResponse<>(true, "Service is up...", null)
        );
    }

    @PostMapping("/auth")
    public ResponseEntity<?> authenticate(@RequestBody final LoginDTO dto) {
        try {
            String token = service.authentication(dto);
            return ResponseEntity.status(HttpStatus.OK).body(
                    new RestApiResponse<>(true, "Get token", token)
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    new RestApiResponse<>(false, e.getMessage(), null)
            );
        }
    }
}
