package orion.TemenosApp.controller;

import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.logging.Logger;

@RestController
public class TestController {

    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(TestController.class);

    @GetMapping(value = "/test")
    public Mono<ResponseEntity<String>> test(){
        LOGGER.debug("Endpoint /test called");
        return Mono.just(ResponseEntity.status(HttpStatus.OK).body("test ok"));
    }


}
