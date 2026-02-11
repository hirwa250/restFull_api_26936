package ac.rw.restfullApiAssignment.controller.taskmanagement;

import ac.rw.restfullApiAssignment.model.taskmanagement.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    private List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;
    
    // Initialize with sample tasks
    public TaskController() {
        tasks.add(new Task(nextId++, "Complete Spring Boot Assignment", 
                "Finish all 5 questions", false, "HIGH", "2026-02-15"));
        tasks.add(new Task(nextId++, "Study for Exam", 
                "Review chapters 1-5", false, "MEDIUM", "2026-02-20"));
        tasks.add(new Task(nextId++, "Buy Groceries", 
                "Get milk, eggs, bread", true, "LOW", "2026-02-11"));
    }
    
    // GET /api/tasks - Get all tasks
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }
    
    // GET /api/tasks/{taskId} - Get task by ID
    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long taskId) {
        for (Task task : tasks) {
            if (task.getTaskId().equals(taskId)) {
                return new ResponseEntity<>(task, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // GET /api/tasks/status?completed={true/false} - Get by status
    @GetMapping("/status")
    public ResponseEntity<List<Task>> getTasksByStatus(@RequestParam boolean completed) {
        List<Task> results = new ArrayList<>();
        
        for (Task task : tasks) {
            if (task.isCompleted() == completed) {
                results.add(task);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // GET /api/tasks/priority/{priority} - Get by priority
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Task>> getTasksByPriority(@PathVariable String priority) {
        List<Task> results = new ArrayList<>();
        
        for (Task task : tasks) {
            if (task.getPriority().equalsIgnoreCase(priority)) {
                results.add(task);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // POST /api/tasks - Create new task
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        task.setTaskId(nextId++);
        tasks.add(task);
        return new ResponseEntity<>(task, HttpStatus.CREATED);
    }
    
    // PUT /api/tasks/{taskId} - Update task
    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long taskId, 
                                           @RequestBody Task updatedTask) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTaskId().equals(taskId)) {
                updatedTask.setTaskId(taskId);
                tasks.set(i, updatedTask);
                return new ResponseEntity<>(updatedTask, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // PATCH /api/tasks/{taskId}/complete - Mark as completed
    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<Task> markAsCompleted(@PathVariable Long taskId) {
        for (Task task : tasks) {
            if (task.getTaskId().equals(taskId)) {
                task.setCompleted(true);
                return new ResponseEntity<>(task, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // DELETE /api/tasks/{taskId} - Delete task
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        boolean removed = tasks.removeIf(task -> task.getTaskId().equals(taskId));
        
        if (removed) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}