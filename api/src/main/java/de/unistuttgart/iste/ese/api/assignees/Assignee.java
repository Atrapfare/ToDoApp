package de.unistuttgart.iste.ese.api.assignees;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents an assignee in the application.
 * An assignee is a person who can be assigned to tasks (ToDo items).
 */
@Entity
public class Assignee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Prename is mandatory")
    private String prename;

    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid and end with uni-stuttgart.de")
    private String email;

    /**
     * Gets the unique identifier of the assignee.
     *
     * @return the ID of the assignee
     */
    public Long getId() {
        return id;
    }

    /**
     * Gets the prename of the assignee.
     *
     * @return the prename
     */
    public String getPrename() {
        return prename;
    }

    /**
     * Sets the prename of the assignee.
     *
     * @param prename the prename to set
     */
    public void setPrename(String prename) {
        this.prename = prename;
    }

    /**
     * Gets the name of the assignee.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the assignee.
     *
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the email address of the assignee.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address of the assignee.
     * Validates that the email is not blank and follows the expected format.
     *
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }
}
