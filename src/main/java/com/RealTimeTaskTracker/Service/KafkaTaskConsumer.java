package com.RealTimeTaskTracker.Service;

import com.RealTimeTaskTracker.Entity.Task;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class KafkaTaskConsumer {
    @KafkaListener(topics = "task-events", groupId = "taskflow-group")
    public void consume(Task task) {
        log.info("📨 Kafka consumed: {}", task);
    }
}
