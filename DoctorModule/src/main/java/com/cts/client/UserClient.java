package com.cts.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import com.cts.dto.TokenValidationResponse;
@FeignClient(name = "UserModule", url = "http://localhost:9091")
public interface UserClient {

	@GetMapping("/app1/api/v1/user/validate-token")
    public TokenValidationResponse validateToken(@RequestHeader("Authorization") String authHeader);

}
