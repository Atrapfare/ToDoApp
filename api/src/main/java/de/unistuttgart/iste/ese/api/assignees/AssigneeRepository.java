package de.unistuttgart.iste.ese.api.assignees;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing Assignee entities.
 * Extends JpaRepository to provide CRUD operations and database interaction for Assignees.
 */
@Repository
public interface AssigneeRepository extends JpaRepository<Assignee, Long> {
}
