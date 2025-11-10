package com.RealTimeTaskTracker.Service;

import com.RealTimeTaskTracker.Entity.Task;
import com.RealTimeTaskTracker.dto.TaskRequest;
import com.RealTimeTaskTracker.model.TaskStatus;
import com.RealTimeTaskTracker.repository.TaskRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@AllArgsConstructor
public class TaskService {
    private final TaskRepository repo;
    private final RedisTemplate<String, Task> redisTemplate;
    private final KafkaTemplate<String, Task> kafkaTemplate;
    private final String PREFIX = "task::";


    public Task create(TaskRequest req) {
        Task task = Task.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .status(TaskStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        Task saved = repo.save(task);

        redisTemplate.opsForValue().set(PREFIX + saved.getId(), saved);
        kafkaTemplate.send("task-events", saved);
        log.info("Created and published task {} ", saved.getId());

        return saved;
    }

    public Task get(Long id) {
        Task cached = redisTemplate.opsForValue().get(PREFIX + id);
        if (cached != null) return cached;

        Task task = repo.findById(id).orElseThrow();
        redisTemplate.opsForValue().set(PREFIX + id, task); // cache it
        return task;
    }


    public Task complete(Long id) {
        Task task = repo.findById(id).orElseThrow();
        task.setStatus(TaskStatus.DONE);
        task.setCompletedAt(LocalDateTime.now());
        repo.save(task);
        redisTemplate.delete(PREFIX + id);
        kafkaTemplate.send("task-events", task);

        return task;

    }
}
