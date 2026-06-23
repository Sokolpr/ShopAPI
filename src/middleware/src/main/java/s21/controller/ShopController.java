package s21.controller;


import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import s21.service.AuthFilter;

import java.util.Enumeration;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ShopController {

    private final RestClient client;
    private final AuthFilter filter;

    @Value("${midlleware}")
    private String backendUrl;

    @RequestMapping({"/api/v1/client/**",
            "/api/v1/address/**",
            "/api/v1/category/**",
            "/api/v1/product/**",
            "/api/v1/image/**",
            "/api/v1/supplier/**"})
      public ResponseEntity<?> proxy(HttpServletRequest request,
                                   @RequestBody(required = false) byte[] body) {
        String path = request.getRequestURI();

        log.info("Попали в миддлеваре");

        filter.doFilter(request);

        String query = request.getQueryString();
        String url =  backendUrl + path + (query != null ? "?" + query : "");



        HttpMethod method = HttpMethod.valueOf(request.getMethod());


        HttpHeaders headers = new HttpHeaders();
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            String headerValue = request.getHeader(headerName);
            headers.add(headerName, headerValue);
        }
        var req = client.method(method)
                .uri(url)
                .headers(h -> h.addAll(headers));
        if (body!= null){
            req.body(body);
        }
        var res= req.retrieve()
                .toEntity(String.class);

        return ResponseEntity.status(HttpStatus.valueOf(res.getStatusCode().value()))
                .body(res.getBody());
    }

    private boolean isSwaggerRequest(String path) {
        return path.contains("/swagger-ui") ||
                path.contains("/v3/api-docs") ||
                path.contains("/swagger") ||
                path.contains("/api-docs") ||
                path.matches(".*\\.(css|js|png|html)$"); // ресурсы Swagger
    }


        @GetMapping("/api/backend/v3/api-docs")
        public ResponseEntity<String> getBackendApiDocs() {
            return RestClient.create()
                    .get()
                    .uri("http://service-backend:8088/api/backend/v3/api-docs")
                    .retrieve()
                    .toEntity(String.class);
        }

}
