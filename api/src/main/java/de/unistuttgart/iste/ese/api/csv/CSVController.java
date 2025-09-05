package de.unistuttgart.iste.ese.api.csv;

import de.unistuttgart.iste.ese.api.assignees.AssigneeRepository;
import de.unistuttgart.iste.ese.api.todos.ToDo;
import de.unistuttgart.iste.ese.api.todos.ToDoRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for managing CSV exports.
 * Provides endpoints for downloading CSV files of ToDo entities.
 */
@RestController
@RequestMapping("/csv-downloads")
public class CSVController {

    @Autowired
    private ToDoRepository todoRepository;

    @Autowired
    private AssigneeRepository assigneeRepository;

    /**
     * Exports all ToDos as a CSV file.
     * The file contains details such as title, description, assignees, and dates.
     *
     * @param response HttpServletResponse used to configure the CSV response
     */
    @GetMapping(value = "/todos", produces = "text/csv")
    public void exportTodosToCSV(HttpServletResponse response) {
        // Set the response type and file name
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"todos.csv\"");

        try (PrintWriter writer = response.getWriter()) {
            // Create a CSV printer with column headers
            CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT
                .withHeader("id", "title", "description", "finished", "assignees", "createdDate", "dueDate", "finishedDate", "category"));

            // Fetch all ToDo entries from the database
            List<ToDo> todos = todoRepository.findAll();

            // Iterate through ToDos and write their data as CSV rows
            for (ToDo todo : todos) {
                // Join assignees' names into a single string separated by "+"
                String assignees = todo.getAssigneeList().stream()
                    .map(assignee -> assignee.getPrename() + " " + assignee.getName())
                    .collect(Collectors.joining("+"));

                // Write a row for the current ToDo
                csvPrinter.printRecord(
                    todo.getId(),
                    todo.getTitle(),
                    todo.getDescription(),
                    todo.isFinished(),
                    assignees.isEmpty() ? "" : assignees,
                    formatDate(todo.getCreatedDate()),
                    formatDate(todo.getDueDate()),
                    formatDate(todo.getFinishedDate()),
                    todo.getCategory()
                );
            }

            // Ensure all data is written to the response
            csvPrinter.flush();
        } catch (IOException e) {
            // Handle exceptions and return an appropriate error response
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to generate CSV", e);
        }
    }

    /**
     * Formats a Date object to a string in the format 'yyyy-MM-dd'.
     * If the date is null, an empty string is returned.
     *
     * @param date the Date to format
     * @return the formatted date as a string
     */
    private String formatDate(Date date) {
        if (date == null) {
            return "";
        }
        return new SimpleDateFormat("yyyy-MM-dd").format(date);
    }
}
