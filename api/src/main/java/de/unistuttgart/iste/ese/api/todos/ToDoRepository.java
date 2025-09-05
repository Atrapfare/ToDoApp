package de.unistuttgart.iste.ese.api.todos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing ToDo entities.
 * Extends JpaRepository to provide CRUD operations and database interaction for ToDo items.
 */
@Repository
public interface ToDoRepository extends JpaRepository<ToDo, Long> {
}
