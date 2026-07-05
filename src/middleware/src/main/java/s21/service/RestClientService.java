package s21.service;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import s21.dto.ChangeCountRequest;
import s21.dto.ChangePriceRequest;

import java.io.OutputStream;
import java.util.Enumeration;

@Service
@RequiredArgsConstructor
public class RestClientService {

    private final RestClient restClient;


    @Value("${middleware}")
    private String backendUrl;
    @Value("${spring.requests.update}")
    private String updatePath;

    public ResponseEntity<String> proxyRequest(HttpServletRequest request, byte[] body) {
        String path = request.getRequestURI();

        String query = request.getQueryString();

        String url = backendUrl + path + (query != null ? "?" + query : "");

        HttpMethod method = HttpMethod.valueOf(request.getMethod());

        HttpHeaders headers = new HttpHeaders();

        Enumeration<String> headerNames = request.getHeaderNames();

        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            String headerValue = request.getHeader(headerName);
            headers.add(headerName, headerValue);
        }

        RestClient.RequestBodySpec req = restClient.method(method)
                .uri(url)
                .headers(h -> h.addAll(headers));
        if (body != null) {
            req.body(body);
        }
        return req.retrieve().toEntity(String.class);
    }


    public void updatePriceProduct(ChangePriceRequest request) {
        String url = backendUrl + updatePath + "/" + request.id().toString() + "/update_price";
        HttpMethod method = HttpMethod.PATCH;

        RestClient.RequestBodySpec req = restClient.method(method).uri(url)
                .body(request.changePrice());


        ResponseEntity<String> res = req.retrieve().toEntity(String.class);

        if(!res.getStatusCode().is2xxSuccessful()){
            throw new RuntimeException(res.getBody());
        }


    }

    public void updateCountProduct(ChangeCountRequest request) {
        String type =  "reduce_stock";
        int count = request.changeCount();
        if(request.changeCount()<0){
            type =  "append_stock";
            count*=-1;
        }
        String url = backendUrl + updatePath + "/" + request.id().toString() +type;
        HttpMethod method = HttpMethod.PATCH;

        RestClient.RequestBodySpec req = restClient.method(method).uri(url).body(count);


        ResponseEntity<String> res = req.retrieve().toEntity(String.class);

        if(!res.getStatusCode().is2xxSuccessful()){
            throw new RuntimeException(res.getBody());
        }
    }
}
