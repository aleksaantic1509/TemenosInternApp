package orion.TemenosApp.repository;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import orion.TemenosApp.model.TimerEntity;
import orion.TemenosApp.model.TimerStatus;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface TimerRepository extends ReactiveCrudRepository<TimerEntity, UUID> {

    Flux<TimerEntity> findAllByStatus(TimerStatus status);

    Flux<TimerEntity> findAllByStatusAndExecuteAtLessThanEqual(TimerStatus status, Long executeAt);


}
