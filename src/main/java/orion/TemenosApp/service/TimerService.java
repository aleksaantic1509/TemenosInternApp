package orion.TemenosApp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import orion.TemenosApp.model.TimerEntity;
import orion.TemenosApp.model.TimerStatus;
import orion.TemenosApp.repository.TimerRepository;
import orion.timescheduler.model.CreateTimerRequest;
import orion.timescheduler.model.Timer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service

public class TimerService implements ITimerService{


    private final TimerRepository timerRepository;

    public TimerService(TimerRepository timerRepository) {
        this.timerRepository = timerRepository;
    }

    @Override
    public Mono<Timer> createTimer(CreateTimerRequest request) {
        long now = System.currentTimeMillis();
        UUID timerId = UUID.randomUUID();
        long executeAt = now + request.getDelay() * 1000L;

        TimerEntity entity = new TimerEntity(
                timerId,
                now,
                request.getDelay(),
                executeAt,
                TimerStatus.PENDING,
                0
        );

        return timerRepository.save(entity)
                .map(this::mapToTimer);
    }

    @Override
    public Mono<Timer> getTimerById(UUID timerId) {
        return timerRepository.findById(timerId)
                .map(this::mapToTimer);
    }

    @Override
    public Flux<Timer> getAllTimers() {
        return timerRepository.findAll()
                .map(this::mapToTimer);
    }

    private Timer mapToTimer(TimerEntity entity) {
        Timer timer = new Timer();
        timer.setTimerId(entity.getTimerId());
        timer.setCreated(entity.getCreated());
        timer.setDelay(entity.getDelay());
        timer.setExecuteAt(entity.getExecuteAt());
        timer.setStatus(entity.getStatus().name());
        timer.setAttempts(entity.getAttempts());
        return timer;
    }







}
