package orion.TemenosApp.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import orion.TemenosApp.model.TimerStatus;

import java.util.UUID;

@Table("timer")
public class TimerEntity {

    @Id
    @Column("timer_id")
    private UUID timerId;

    @Column("created")
    private Long created;

    @Column("delay")
    private Integer delay;

    @Column("execute_at")
    private Long executeAt;

    @Column("status")
    private TimerStatus status;

    @Column("attempts")
    private Integer attempts;

    public TimerEntity() {
    }

    public TimerEntity(UUID timerId, Long created, Integer delay, Long executeAt, TimerStatus status, Integer attempts) {
        this.timerId = timerId;
        this.created = created;
        this.delay = delay;
        this.executeAt = executeAt;
        this.status = status;
        this.attempts = attempts;
    }

    public UUID getTimerId() {
        return timerId;
    }

    public void setTimerId(UUID timerId) {
        this.timerId = timerId;
    }

    public Long getCreated() {
        return created;
    }

    public void setCreated(Long created) {
        this.created = created;
    }

    public Integer getDelay() {
        return delay;
    }

    public void setDelay(Integer delay) {
        this.delay = delay;
    }

    public Long getExecuteAt() {
        return executeAt;
    }

    public void setExecuteAt(Long executeAt) {
        this.executeAt = executeAt;
    }

    public TimerStatus getStatus() {
        return status;
    }

    public void setStatus(TimerStatus status) {
        this.status = status;
    }

    public Integer getAttempts() {
        return attempts;
    }

    public void setAttempts(Integer attempts) {
        this.attempts = attempts;
    }
}