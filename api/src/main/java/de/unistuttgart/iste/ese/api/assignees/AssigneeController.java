package de.unistuttgart.iste.ese.api.assignees;

import de.unistuttgart.iste.ese.api.todos.ToDo;
import de.unistuttgart.iste.ese.api.todos.ToDoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing assignees.
 * Provides endpoints for creating, retrieving, updating, and deleting assignees.
 */
@RestController
@RequestMapping("/assignees")
public class AssigneeController {

    @Autowired
    private AssigneeRepository assigneeRepository;

    @Autowired
    private ToDoRepository todoRepository;

    /**
     * Retrieves all assignees from the database.
     *
     * @return a list of all assignees
     */
    @GetMapping
    public List<Assignee> getAllAssignees() {
        return assigneeRepository.findAll();
    }

    /**
     * Retrieves an assignee by their ID.
     *
     * @param id the ID of the assignee to retrieve
     * @return a ResponseEntity containing the assignee if found, otherwise a 404 status
     */
    @GetMapping("/{id}")
    public ResponseEntity<Assignee> getAssigneeById(@PathVariable Long id) {
        return assigneeRepository.findById(id)
            .map(assignee -> ResponseEntity.status(HttpStatus.CREATED).body(assignee))
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /**
     * Creates a new assignee.
     * Validates that the provided data meets certain criteria.
     *
     * @param assignee the Assignee object to be created
     * @return a ResponseEntity containing the created assignee or an error status
     */
    @PostMapping
    public ResponseEntity<Assignee> createAssignee(@RequestBody Assignee assignee) {
        // Validate that required fields are not null or empty
        if (assignee.getPrename() == null || assignee.getPrename().isEmpty() ||
            assignee.getName() == null || assignee.getName().isEmpty() ||
            assignee.getEmail() == null || assignee.getEmail().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        // Validate email format
        if (!assignee.getEmail().contains("@") || !assignee.getEmail().endsWith("uni-stuttgart.de") ||
            assignee.getEmail().equals("uni-stuttgart.de") || assignee.getEmail().startsWith("@")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }

        Assignee savedAssignee = assigneeRepository.save(assignee);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAssignee);
    }

    /**
     * Updates an existing assignee by ID.
     * Validates the input and updates the database record if found.
     *
     * @param id       the ID of the assignee to update
     * @param assignee the updated Assignee object
     * @return a ResponseEntity containing the updated assignee or an error status
     */
    @PutMapping("/{id}")
    public ResponseEntity<Assignee> updateAssignee(@PathVariable Long id, @RequestBody Assignee assignee) {
        Optional<Assignee> optionalAssignee = assigneeRepository.findById(id);
        if (optionalAssignee.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // Validate that required fields are not null or empty
        if (assignee.getPrename() == null || assignee.getPrename().isEmpty() ||
            assignee.getName() == null || assignee.getName().isEmpty() ||
            assignee.getEmail() == null || assignee.getEmail().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        // Validate email format
        if (!assignee.getEmail().contains("@") || !assignee.getEmail().endsWith("uni-stuttgart.de") ||
            assignee.getEmail().equals("uni-stuttgart.de")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        // Update existing assignee
        Assignee existingAssignee = optionalAssignee.get();
        existingAssignee.setPrename(assignee.getPrename());
        existingAssignee.setName(assignee.getName());
        existingAssignee.setEmail(assignee.getEmail());
        Assignee updatedAssignee = assigneeRepository.save(existingAssignee);

        return ResponseEntity.ok(updatedAssignee);
    }

    /**
     * Deletes an assignee by ID.
     * Removes the assignee from all associated to-do items and then deletes the assignee record.
     *
     * @param id the ID of the assignee to delete
     * @return a ResponseEntity indicating the outcome of the operation
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignee(@PathVariable Long id) {
        Optional<Assignee> optionalAssignee = assigneeRepository.findById(id);
        if (optionalAssignee.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Assignee assignee = optionalAssignee.get();

        // Remove the assignee from all to-do items
        List<ToDo> todosWithAssignee = todoRepository.findAll();
        for (ToDo todo : todosWithAssignee) {
            if (todo.getAssigneeList().contains(assignee)) {
                todo.getAssigneeList().remove(assignee);
                todoRepository.save(todo);
            }
        }

        // Delete the assignee
        assigneeRepository.deleteById(id);

        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
