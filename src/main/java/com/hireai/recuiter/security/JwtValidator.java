package com.hireai.recuiter.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class JwtValidator {

    @Value("${auth.service.url}")
    private String authServiceUrl;
    
    @Autowired
    private HttpServletRequest request;

    private final RestTemplate restTemplate = new RestTemplate();

//    public UserDTO validateToken(String token) {
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("Authorization", token);
//        HttpEntity<Void> entity = new HttpEntity<>(headers);
//
//        ResponseEntity<UserDTO> response = restTemplate.exchange(
//            authServiceUrl + "/api/auth/validate",
//            HttpMethod.GET,
//            entity,
//            UserDTO.class
//        );
//
//        return response.getBody();
//    }
//    
//   
//
//    public UserDTO getUserFromPrincipal(Principal principal) {
//        return (UserDTO) request.getAttribute("user");
//    }
}

