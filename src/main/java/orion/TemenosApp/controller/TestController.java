package orion.TemenosApp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import reactor.core.publisher.Mono;

public class TestController {

    @GetMapping(value = "/test")
    public Mono<ResponseEntity<String>> test(){
        return Mono.just(ResponseEntity.status(HttpStatus.OK).body("test ok"));
    }
}
