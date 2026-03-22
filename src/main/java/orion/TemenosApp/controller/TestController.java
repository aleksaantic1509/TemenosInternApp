package orion.TemenosApp.controller;

import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import orion.timescheduler.api.TimersApi;
import orion.timescheduler.model.Timer;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.logging.Logger;

@RestController
public class TestController implements TimersApi {

    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(TestController.class);

    @GetMapping(value = "/test")
    public Mono<ResponseEntity<String>> test(){
        LOGGER.debug("Endpoint /test called");
        return Mono.just(ResponseEntity.status(HttpStatus.OK).body("test ok"));
    }


    @Override
    public Mono<ResponseEntity<Timer>> getTimer(UUID timerId, ServerWebExchange exchange) {
        return TimersApi.super.getTimer(timerId, exchange);
    }
}
