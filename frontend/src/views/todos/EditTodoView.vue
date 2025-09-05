<template>
    <div class="container my-5">
        <h1 class="mb-4 text-center">Edit Todo</h1>
        <div v-if="!todo" class="alert alert-warning text-center">
            Loading Todo...
        </div>
        <div v-else>
            <form @submit.prevent="updateTodo">
                <div class="mb-3">
                    <label for="title" class="form-label">Title</label>
                    <input
                        type="text"
                        id="title"
                        class="form-control"
                        v-model="todo.title"
                        required
                    />
                </div>
                <div class="mb-3">
                    <label for="description" class="form-label">Description</label>
                    <textarea
                        id="description"
                        class="form-control"
                        v-model="todo.description"
                        rows="3"
                        maxlength="255"
                        required
                    ></textarea>
                    <small class="form-text text-muted">
                        {{ 255 - todo.description.length }} characters remaining
                    </small>
                </div>
                <div class="mb-3">
                    <label for="dueDate" class="form-label">Due Date</label>
                    <input
                        type="datetime-local"
                        id="dueDate"
                        class="form-control"
                        v-model="formattedDueDate"
                        required
                    />
                </div>
                <div class="mb-3">
                    <label class="form-label">Assignees</label>
                    <div class="list-group">
                        <div
                            v-for="assignee in allAssignees"
                            :key="assignee.id"
                            class="list-group-item d-flex align-items-center"
                        >
                            <input
                                class="form-check-input me-2"
                                type="checkbox"
                                :id="`assignee-${assignee.id}`"
                                :value="assignee.id"
                                v-model="selectedAssignees"
                            />
                            <label class="form-check-label w-100" :for="`assignee-${assignee.id}`">
                                <span class="badge bg-success rounded-pill me-2">ID: {{ assignee.id }}</span>
                                {{ assignee.prename }} {{ assignee.name }}
                            </label>
                        </div>
                    </div>
                </div>
                <div class="d-flex justify-content-between">
                    <button type="button" class="btn btn-danger ms-2" @click="deleteTodo">Delete Todo</button>
                    <button type="submit" class="btn btn-primary">Save Changes</button>
                </div>
            </form>
        </div>
    </div>
</template>

<script>
import axios from "axios";
import {onMounted, ref} from "vue";
import {useRoute, useRouter} from "vue-router";

export default {
    name: "EditTodoView", // Name of the component for better debugging
    setup(props, {emit}) {
        const route = useRoute(); // To access route parameters
        const router = useRouter(); // Router instance for navigation
        const todo = ref(null); // Holds the Todo object to be edited
        const allAssignees = ref([]); // List of all available assignees
        const selectedAssignees = ref([]); // List of selected assignee IDs
        const formattedDueDate = ref(""); // Formatted string for the due date input field

        // Fetches the Todo details from the server
        const fetchTodo = async () => {
            try {
                const response = await axios.get(
                    `http://localhost:8080/api/v1/todos/${route.params.id}`
                );
                todo.value = response.data; // Populate the Todo data
                selectedAssignees.value = todo.value.assigneeList.map(
                    (assignee) => assignee.id // Extract selected assignee IDs
                );
            } catch (error) {
                console.error("Error fetching todo:", error);
                emit("send-toast", "Failed to fetch todo.", 0); // Emit failure toast
            }
        };

        // Fetches all assignees from the server
        const fetchAssignees = async () => {
            try {
                const response = await axios.get(
                    "http://localhost:8080/api/v1/assignees"
                );
                allAssignees.value = response.data; // Populate the list of assignees
            } catch (error) {
                console.error("Error fetching assignees:", error);
                emit("send-toast", "Failed to fetch assignees.", 0); // Emit failure toast
            }
        };

        // Periodically fetches the latest list of assignees every 3 seconds
        const updateAssigneesRealtime = () => {
            setInterval(async () => {
                try {
                    const response = await axios.get(
                        "http://localhost:8080/api/v1/assignees"
                    );
                    allAssignees.value = response.data; // Update the assignee list
                } catch (error) {
                    console.error("Error fetching updated assignees");
                }
            }, 3000);
        };

        // Updates the Todo on the server with the edited details
        const updateTodo = async () => {
            try {
                // Convert formatted due date back to a timestamp
                todo.value.dueDate = new Date(formattedDueDate.value).getTime();

                // Send PUT request to update the Todo
                await axios.put(
                    `http://localhost:8080/api/v1/todos/${todo.value.id}`,
                    {
                        title: todo.value.title,
                        description: todo.value.description,
                        finished: false, // Ensure the Todo remains unfinished
                        assigneeIdList: selectedAssignees.value, // Updated assignee IDs
                        dueDate: todo.value.dueDate, // Updated due date
                    }
                );

                // Emit success toast and navigate to Todos list
                emit("send-toast", "Todo updated successfully", 1);
                await router.push("/todos");
            } catch (error) {
                emit("send-toast", "Failed to update todo. Please try again.", 0); // Emit failure toast
            }
        };

        // Deletes the Todo from the server
        const deleteTodo = async () => {
            try {
                await axios.delete(
                    `http://localhost:8080/api/v1/todos/${todo.value.id}`
                );

                // Emit success toast and navigate to Todos list
                emit("send-toast", "Todo deleted successfully", 1);
                await router.push("/todos");
            } catch (error) {
                emit("send-toast", "Failed to delete todo. Please try again.", 0); // Emit failure toast
            }
        };

        // Format the due date from the server to match the datetime-local input format
        onMounted(async () => {
            await fetchTodo(); // Fetch Todo details
            await fetchAssignees(); // Fetch the list of assignees
            updateAssigneesRealtime(); // Start real-time updates for assignees

            // If Todo is fetched, format its due date for the input field
            if (todo.value) {
                const date = new Date(todo.value.dueDate);
                const year = date.getFullYear();
                const month = String(date.getMonth() + 1).padStart(2, "0");
                const day = String(date.getDate()).padStart(2, "0");
                const hours = String(date.getHours()).padStart(2, "0");
                const minutes = String(date.getMinutes()).padStart(2, "0");

                formattedDueDate.value = `${year}-${month}-${day}T${hours}:${minutes}`;
            }
        });

        return {
            todo,                 // Reactive Todo object
            formattedDueDate,     // Reactive due date string
            updateTodo,           // Function to update the Todo
            deleteTodo,           // Function to delete the Todo
            allAssignees,         // List of all assignees
            selectedAssignees,    // List of selected assignee IDs
        };
    },
};
</script>

<style scoped>
.container {
    max-width: 50em;
}

.badge {
    font-size: 0.85rem;
    padding: 0.5em;
}
</style>
