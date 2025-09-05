package de.unistuttgart.iste.ese.api.todos;

import de.unistuttgart.iste.ese.api.TodoModel;
import de.unistuttgart.iste.ese.api.assignees.Assignee;
import de.unistuttgart.iste.ese.api.assignees.AssigneeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * REST controller for managing ToDo items.
 * This controller provides endpoints for creating, retrieving, updating, and deleting ToDo entities.
 */
@RestController
@RequestMapping("/todos")
public class ToDoController {

    @Autowired
    private ToDoRepository todoRepository;

    @Autowired
    private AssigneeRepository assigneeRepository;

    private final TodoModel todoModel;

    /**
     * Constructs the ToDoController and initializes the PMML model for category prediction.
     */
    public ToDoController() {
        this.todoModel = new TodoModel("model.pmml");
    }

    /**
     * Retrieves a list of all ToDo items.
     *
     * @return a list of all ToDo entities
     */
    @GetMapping
    public List<ToDo> getAllToDos() {
        return todoRepository.findAll();
    }

    /**
     * Retrieves a specific ToDo item by its ID.
     *
     * @param id the ID of the ToDo to retrieve
     * @return a ResponseEntity containing the ToDo if found, otherwise a 404 status
     */
    @GetMapping("/{id}")
    public ResponseEntity<ToDo> getToDoById(@PathVariable Long id) {
        return todoRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /**
     * Creates a new ToDo item.
     * Predicts the category using the PMML model based on the title.
     *
     * @param requestBody a map containing the ToDo details such as title, description, and assignees
     * @return a ResponseEntity containing the created ToDo or an error status
     */
    @PostMapping
    public ResponseEntity<ToDo> createToDo(@RequestBody Map<String, Object> requestBody) {
        try {
            String title = (String) requestBody.get("title");
            if (title == null || title.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
            }

            String description = (String) requestBody.getOrDefault("description", "");

            // Predict the category using the title
            String predictedCategory = todoModel.predictClass(title);

            // Handle assignee IDs and validate uniqueness
            List<Integer> assigneeIdList = (List<Integer>) requestBody.get("assigneeIdList");
            List<Assignee> assignees = null;
            if (assigneeIdList != null) {
                if (assigneeIdList.stream().distinct().count() != assigneeIdList.size()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
                }

                assignees = assigneeIdList.stream()
                    .map(id -> assigneeRepository.findById(id.longValue()))
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();

                if (assignees.size() != assigneeIdList.size()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
                }
            }

            // Convert dueDate from milliseconds to Date
            Long dueDateMillis = (Long) requestBody.get("dueDate");
            Date dueDate = (dueDateMillis != null && dueDateMillis >= 0) ? new Date(dueDateMillis) : null;

            // Create and save the new ToDo
            ToDo toDo = new ToDo();
            toDo.setTitle(title);
            toDo.setDescription(description);
            toDo.setCategory(predictedCategory);
            toDo.setAssigneeList(assignees);
            toDo.setDueDate(dueDate);
            toDo.setCreatedDate(new Date());
            toDo.setFinished(false);

            ToDo savedToDo = todoRepository.save(toDo);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedToDo);

        } catch (ClassCastException | NullPointerException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    /**
     * Updates an existing ToDo item.
     * Predicts the category based on the title if it is changed.
     *
     * @param id          the ID of the ToDo to update
     * @param requestBody a map containing the fields to update
     * @return a ResponseEntity containing the updated ToDo or an error status
     */
    @PutMapping("/{id}")
    public ResponseEntity<ToDo> updateToDo(@PathVariable Long id, @RequestBody Map<String, Object> requestBody) {
        try {
            Optional<ToDo> optionalToDo = todoRepository.findById(id);
            if (optionalToDo.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }

            ToDo existingToDo = optionalToDo.get();

            // Update title and predict category if it has changed
            String title = (String) requestBody.getOrDefault("title", existingToDo.getTitle());
            if (!title.equals(existingToDo.getTitle())) {
                existingToDo.setCategory(todoModel.predictClass(title));
            }
            existingToDo.setTitle(title);

            // Update description
            String description = (String) requestBody.getOrDefault("description", existingToDo.getDescription());
            existingToDo.setDescription(description);

            // Update due date
            Long dueDateMillis = (Long) requestBody.get("dueDate");
            if (dueDateMillis != null) {
                existingToDo.setDueDate(new Date(dueDateMillis));
            }

            // Update finished status and set finished date
            Boolean finished = (Boolean) requestBody.get("finished");
            if (finished != null) {
                existingToDo.setFinished(finished);
                existingToDo.setFinishedDate(finished ? new Date() : null);
            }

            // Update assignee list
            List<Integer> assigneeIdList = (List<Integer>) requestBody.get("assigneeIdList");
            if (assigneeIdList != null) {
                if (assigneeIdList.stream().distinct().count() != assigneeIdList.size()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
                }

                List<Assignee> assignees = assigneeIdList.stream()
                    .map(idValue -> assigneeRepository.findById(idValue.longValue()))
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();

                existingToDo.getAssigneeList().clear();
                existingToDo.getAssigneeList().addAll(assignees);
            }

            // Save and return the updated ToDo
            ToDo updatedToDo = todoRepository.save(existingToDo);
            return ResponseEntity.ok(updatedToDo);

        } catch (ClassCastException | NullPointerException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    /**
     * Deletes a ToDo item by its ID.
     * Ensures associations with assignees are cleared before deletion.
     *
     * @param id the ID of the ToDo to delete
     * @return a ResponseEntity indicating the outcome of the deletion
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteToDo(@PathVariable Long id) {
        Optional<ToDo> optionalToDo = todoRepository.findById(id);
        if (optionalToDo.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        ToDo toDo = optionalToDo.get();

        // Clear associations with assignees
        toDo.getAssigneeList().clear();
        todoRepository.save(toDo);

        // Delete the ToDo
        todoRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
