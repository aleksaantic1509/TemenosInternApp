package orion.TemenosApp.service;

import orion.timescheduler.model.CreateTimerRequest;
import orion.timescheduler.model.Timer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface ITimerService {

    Mono<Timer> createTimer(CreateTimerRequest request);

    Mono<Timer> getTimerById(UUID timerId);

    Flux<Timer> getAllTimers();
}
