<template>
    <div class="d-flex">
        <div class="container my-5 flex-grow-1">
            <h1 class="mb-4 text-center">Create Todo</h1>
            <form @submit.prevent="createTodo">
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
                <button type="submit" class="btn btn-primary">Create Todo</button>
            </form>
        </div>
    </div>
</template>

<script>
import axios from "axios";
import {onMounted, ref} from "vue";
import {useRouter} from "vue-router";

export default {
    name: "CreateTodoView",
    setup(props, {emit}) {
        const router = useRouter();
        const todo = ref({
            title: "",        // Title of the Todo
            description: "",  // Description of the Todo
        });
        const allAssignees = ref([]); // List of all available assignees
        const selectedAssignees = ref([]); // List of selected assignee IDs
        const formattedDueDate = ref(""); // Due date as a formatted string

        // Fetch all assignees from the API
        const fetchAssignees = async () => {
            try {
                const response = await axios.get("http://localhost:8080/api/v1/assignees");
                allAssignees.value = response.data; // Populate the list of assignees
            } catch (error) {
                emit("send-toast", "Failed to fetch assignees.", 0);
            }
        };

        // Create a new Todo
        const createTodo = async () => {
            try {
                // Convert formatted due date to a timestamp
                const dueDateTimestamp = new Date(formattedDueDate.value).getTime();

                // Send POST request to create the Todo
                await axios.post("http://localhost:8080/api/v1/todos", {
                    title: todo.value.title,
                    description: todo.value.description,
                    assigneeIdList: selectedAssignees.value,
                    dueDate: dueDateTimestamp,
                });

                // Emit success toast message and navigate back to Todos list
                emit("send-toast", "Todo created successfully", 1);
                await router.push("/todos");
            } catch (error) {
                emit("send-toast", "Failed to create todo. Please try again.", 0);
            }
        };

        // Fetch assignees when the component is mounted
        onMounted(() => {
            fetchAssignees();
        });

        return {
            todo,                 // Reactive object for Todo details
            formattedDueDate,     // Formatted string for the due date
            createTodo,           // Function to create a Todo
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
