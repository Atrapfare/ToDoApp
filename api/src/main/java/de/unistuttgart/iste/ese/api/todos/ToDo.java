package de.unistuttgart.iste.ese.api.todos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import de.unistuttgart.iste.ese.api.assignees.Assignee;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.Date;
import java.util.List;

/**
 * Represents a to-do item in the application.
 * A to-do item can have a title, description, assignees, and various timestamps (e.g., due date).
 */
@Entity
public class ToDo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is mandatory")
    private String title;

    private String description;

    private boolean finished;

    @ManyToMany
    @JoinTable(
        name = "to_do_assignee_list",
        joinColumns = @JoinColumn(name = "to_do_id"),
        inverseJoinColumns = @JoinColumn(name = "assignee_list_id")
    )
    private List<Assignee> assigneeList;

    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Date dueDate;

    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Date createdDate;

    @Temporal(TemporalType.TIMESTAMP)
    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Date finishedDate;

    private String category;

    /**
     * Gets the unique identifier of the to-do item.
     *
     * @return the ID of the to-do
     */
    public Long getId() {
        return id;
    }

    /**
     * Gets the title of the to-do item.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the to-do item.
     *
     * @param title the title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the description of the to-do item.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the to-do item.
     *
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the list of assignees associated with the to-do item.
     *
     * @return the list of assignees
     */
    public List<Assignee> getAssigneeList() {
        return assigneeList;
    }

    /**
     * Sets the list of assignees for the to-do item.
     *
     * @param assigneeList the list of assignees to set
     */
    public void setAssigneeList(List<Assignee> assigneeList) {
        this.assigneeList = assigneeList;
    }

    /**
     * Gets the due date of the to-do item.
     *
     * @return the due date
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Sets the due date of the to-do item.
     *
     * @param dueDate the due date to set
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Gets the creation date of the to-do item.
     *
     * @return the created date
     */
    public Date getCreatedDate() {
        return createdDate;
    }

    /**
     * Sets the creation date of the to-do item.
     *
     * @param createdDate the creation date to set
     */
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Gets the finished date of the to-do item.
     *
     * @return the finished date
     */
    public Date getFinishedDate() {
        return finishedDate;
    }

    /**
     * Sets the finished date of the to-do item.
     *
     * @param finishedDate the finished date to set
     */
    public void setFinishedDate(Date finishedDate) {
        this.finishedDate = finishedDate;
    }

    /**
     * Checks if the to-do item is marked as finished.
     *
     * @return true if the item is finished, otherwise false
     */
    public boolean isFinished() {
        return finished;
    }

    /**
     * Marks the to-do item as finished or unfinished.
     *
     * @param finished true to mark as finished, false otherwise
     */
    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public String getCategory() {
        return category;
    }

    /**
     * Sets the category of the to-do item.
     *
     * @param category category to set in to-do item
     */
    public void setCategory(String category) {
        this.category = category;
    }
}
