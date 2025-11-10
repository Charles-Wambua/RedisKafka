package com.RealTimeTaskTracker.Controller;

import com.RealTimeTaskTracker.Entity.Task;
import com.RealTimeTaskTracker.Service.TaskService;
import com.RealTimeTaskTracker.dto.TaskRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Tasks", description = "Endpoints for managing tasks")
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @Operation(summary = "Create a new task", description = "Creates a task based on the provided request body")
     @PostMapping
    public ResponseEntity<Task> create(@RequestBody TaskRequest request){
         return ResponseEntity.ok(taskService.create(request));
     }
    @Operation(summary = "Get selected task", description = "Gets task based on the provided id")
     @GetMapping("/{id}")
    public ResponseEntity<Task> get(@PathVariable Long id){
         return ResponseEntity.ok(taskService.get(id));

     }
    @Operation(summary = "Update a task", description = "Updates a task based on the provided request body")
     @PutMapping("/{id}/complete")
    public ResponseEntity<Task> update (@PathVariable Long id){
         return ResponseEntity.ok(taskService.complete(id));
     }

}
