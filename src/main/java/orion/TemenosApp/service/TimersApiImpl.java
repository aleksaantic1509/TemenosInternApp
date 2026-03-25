package orion.TemenosApp.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ServerWebExchange;
import orion.timescheduler.api.TimersApi;
import orion.timescheduler.model.CreateTimerRequest;
import orion.timescheduler.model.Timer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class TimersApiImpl implements TimersApi {

    private final TimerService timerService;

    public TimersApiImpl(TimerService timerService) {
        this.timerService = timerService;
    }


    @Override
    public Mono<ResponseEntity<Timer>> createTimer(Mono<CreateTimerRequest> createTimerRequest, org.springframework.web.server.ServerWebExchange exchange) {
        return createTimerRequest
                .flatMap(timerService::createTimer)
                .map(ResponseEntity::ok);
    }


    @Override
    public Mono<ResponseEntity<Timer>> getTimer(UUID timerId, org.springframework.web.server.ServerWebExchange exchange) {
        return timerService.getTimerById(timerId)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @Override
    public Mono<ResponseEntity<Flux<Timer>>> getAllTimers(org.springframework.web.server.ServerWebExchange exchange) {
        return Mono.just(ResponseEntity.ok(timerService.getAllTimers()));
    }

    @Override
    public Mono<ResponseEntity<Void>> deleteTimer(UUID timerId, ServerWebExchange exchange) {
        return TimersApi.super.deleteTimer(timerId, exchange);
    }


}
