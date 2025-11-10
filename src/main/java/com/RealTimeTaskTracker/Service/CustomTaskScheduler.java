package com.RealTimeTaskTracker.Service;

import com.RealTimeTaskTracker.Entity.Task;
import com.RealTimeTaskTracker.model.TaskStatus;
import com.RealTimeTaskTracker.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomTaskScheduler {
    private final TaskRepository repo;

    @Scheduled(fixedRate = 60000)
    public void cleanUp() {
        List<Task> doneTasks = repo.findByStatus(TaskStatus.DONE);
        doneTasks.stream()
                .filter(t -> t.getCompletedAt().isBefore(LocalDateTime.now().minusMinutes(5)))
                .forEach(task -> {
                    repo.delete(task);
                    log.info("🧹 Deleted old completed task {}", task.getId());
                });
    }
}

