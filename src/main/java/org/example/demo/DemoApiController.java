package org.example.demo;

import org.example.api.ApiApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DemoApiController implements ApiApi {
    @Override
    public ResponseEntity<Integer> apiV1DemoPost(List<Integer> requestBody) {
        return ResponseEntity.of(requestBody.stream().reduce(Integer::sum));
    }
}
