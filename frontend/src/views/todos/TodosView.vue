<template>
    <div class="container mt-5">
        <h1 class="mb-4 text-center">Todos</h1>
        <div class="mb-4">
            <div class="row">
                <div class="col-md-6 mb-3">
                    <input type="text" v-model="filters.title" class="form-control" placeholder="Filter by title"/>
                </div>
                <div class="col-md-6 mb-3 d-flex justify-content-end">
                    <select v-model="sortCriteria" class="form-select w-auto me-2">
                        <option value="title">Sort by Title</option>
                        <option value="dueDate">Sort by Due Date</option>
                    </select>
                    <select v-model="sortDirection" class="form-select w-auto">
                        <option value="asc">Ascending</option>
                        <option value="desc">Descending</option>
                    </select>
                    <a class="btn btn-warning mx-2" @click="downloadCSV">
                        <i class="bi bi-download me-1"></i>
                        Export todos
                    </a>
                </div>
            </div>
        </div>
        <div v-if="filteredAndSortedTodos.length === 0" class="alert alert-warning text-center">
            No todos found
        </div>
        <div v-else>
            <!-- Pending Todos -->
            <div class="mb-5">
                <h2 class="mb-3">Pending</h2>
                <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 g-3 mb-5">
                    <div v-for="todo in filteredAndSortedTodos.filter(todo => !todo.finished)" :key="todo.id"
                         class="col">
                        <div class="card h-100">
                            <div class="card-body">
                                <h5 class="card-title">{{ todo.title }}</h5>
                                <p class="card-text text-muted">{{ todo.description }}</p>
                                <span :class="['badge', categoryBadgeClass(todo.category)]">
                                    {{ todo.category || 'No Category' }}
                                </span>
                                <div v-if="new Date(todo.dueDate) < new Date()">
                                    <small class="text-danger fw-bold">Due Date:
                                        {{ new Date(todo.dueDate).toLocaleString() }}</small>
                                </div>
                                <div v-if="new Date(todo.dueDate) >= new Date()">
                                    <small class="text-muted fw-bold">Due Date:
                                        {{ new Date(todo.dueDate).toLocaleString() }}</small>
                                </div>
                                <div v-if="todo.assigneeList && todo.assigneeList.length > 0" class="mt-3">
                                    <div v-if="todo.assigneeList.length <= 3">
                                        <!-- Display assignees directly if there are 3 or fewer -->
                                        <div v-for="assignee in todo.assigneeList" :key="assignee.id"
                                             class="d-flex align-items-center mb-2">
                                            <div class="me-2">
                                                <span class="badge bg-danger rounded-pill me-3">ID: {{
                                                        assignee.id
                                                    }}</span>
                                            </div>
                                            <div>
                                                <strong>{{ assignee.prename }} {{ assignee.name }}</strong>
                                                <br>
                                                <small class="text-muted">{{ assignee.email }}</small>
                                            </div>
                                        </div>
                                    </div>
                                    <div v-else>
                                        <!-- Use accordion if there are more than 3 assignees -->
                                        <div class="accordion" :id="'accordionAssignees' + todo.id">
                                            <div class="accordion-item">
                                                <h2 class="accordion-header" :id="'headingAssignees' + todo.id">
                                                    <button class="accordion-button collapsed" type="button"
                                                            data-bs-toggle="collapse"
                                                            :data-bs-target="'#collapseAssignees' + todo.id"
                                                            aria-expanded="false"
                                                            :aria-controls="'collapseAssignees' + todo.id">
                                                        Show Assignees ({{ todo.assigneeList.length }})
                                                    </button>
                                                </h2>
                                                <div :id="'collapseAssignees' + todo.id"
                                                     class="accordion-collapse collapse"
                                                     :aria-labelledby="'headingAssignees' + todo.id"
                                                     :data-bs-parent="'#accordionAssignees' + todo.id">
                                                    <div class="accordion-body">
                                                        <div v-for="assignee in todo.assigneeList" :key="assignee.id"
                                                             class="d-flex align-items-center mb-2">
                                                            <div class="me-2">
                                                                <span class="badge bg-danger rounded-pill me-3">ID: {{
                                                                        assignee.id
                                                                    }}</span>
                                                            </div>
                                                            <div>
                                                                <strong>{{ assignee.prename }} {{
                                                                        assignee.name
                                                                    }}</strong>
                                                                <br>
                                                                <small class="text-muted">{{ assignee.email }}</small>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="card-footer d-flex justify-content-between align-items-center">
                                <div v-if="new Date(todo.dueDate) < new Date()">
                                    <span class="text-danger">Overdue</span>
                                </div>
                                <div v-if="new Date(todo.dueDate) >= new Date()">
                                    <span class="text-warning">Pending</span>
                                </div>
                                <div>
                                    <button @click="markAsFinished(todo)" class="btn btn-sm btn-success me-2">Mark as
                                        Finished
                                    </button>
                                    <router-link :to="`/todos/edit/${todo.id}`" class="btn btn-sm btn-primary">Edit
                                    </router-link>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Finished Todos -->
            <div v-if="filteredAndSortedTodos.filter(todo => todo.finished).length > 0" class="accordion mb-5"
                 id="finishedTodosAccordion">
                <div class="accordion-item">
                    <h2 class="accordion-header" id="headingFinishedTodos">
                        <button class="accordion-button" type="button" data-bs-toggle="collapse"
                                data-bs-target="#collapseFinishedTodos" aria-expanded="true"
                                aria-controls="collapseFinishedTodos">
                            Finished
                        </button>
                    </h2>
                    <div id="collapseFinishedTodos" class="accordion-collapse collapse"
                         :class="{ show: finishedTodosVisible }" aria-labelledby="headingFinishedTodos"
                         data-bs-parent="#finishedTodosAccordion">
                        <div class="accordion-body">
                            <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 g-3">
                                <div v-for="todo in filteredAndSortedTodos.filter(todo => todo.finished)" :key="todo.id"
                                     class="col">
                                    <div class="card h-100">
                                        <div class="card-body">
                                            <h5 class="card-title">{{ todo.title }}</h5>
                                            <p class="card-text text-muted">{{ todo.description }}</p>
                                            <span :class="['badge', categoryBadgeClass(todo.category)]">
                                                {{ todo.category || 'No Category' }}
                                            </span>
                                            <br>
                                            <small>Finished Date: {{
                                                    new Date(todo.finishedDate).toLocaleString()
                                                }}</small>
                                            <div v-if="todo.assigneeList && todo.assigneeList.length > 0" class="mt-3">
                                                <div v-if="todo.assigneeList.length <= 3">
                                                    <!-- Display assignees directly if there are 3 or fewer -->
                                                    <div v-for="assignee in todo.assigneeList" :key="assignee.id"
                                                         class="d-flex align-items-center mb-2">
                                                        <div class="me-2">
                                                            <span class="badge bg-danger rounded-pill me-3">ID: {{
                                                                    assignee.id
                                                                }}</span>
                                                        </div>
                                                        <div>
                                                            <strong>{{ assignee.prename }} {{ assignee.name }}</strong>
                                                            <br>
                                                            <small class="text-muted">{{ assignee.email }}</small>
                                                        </div>
                                                    </div>
                                                </div>
                                                <div v-else>
                                                    <!-- Use accordion if there are more than 3 assignees -->
                                                    <div class="accordion" :id="'accordionAssigneesFinished' + todo.id">
                                                        <div class="accordion-item">
                                                            <h2 class="accordion-header"
                                                                :id="'headingAssigneesFinished' + todo.id">
                                                                <button class="accordion-button collapsed" type="button"
                                                                        data-bs-toggle="collapse"
                                                                        :data-bs-target="'#collapseAssigneesFinished' + todo.id"
                                                                        aria-expanded="false"
                                                                        :aria-controls="'collapseAssigneesFinished' + todo.id">
                                                                    Show Assignees ({{ todo.assigneeList.length }})
                                                                </button>
                                                            </h2>
                                                            <div :id="'collapseAssigneesFinished' + todo.id"
                                                                 class="accordion-collapse collapse"
                                                                 :aria-labelledby="'headingAssigneesFinished' + todo.id"
                                                                 :data-bs-parent="'#accordionAssigneesFinished' + todo.id">
                                                                <div class="accordion-body">
                                                                    <div v-for="assignee in todo.assigneeList"
                                                                         :key="assignee.id"
                                                                         class="d-flex align-items-center mb-2">
                                                                        <div class="me-2">
                                                                            <span
                                                                                class="badge bg-danger rounded-pill me-3">ID: {{
                                                                                    assignee.id
                                                                                }}</span>
                                                                        </div>
                                                                        <div>
                                                                            <strong>{{ assignee.prename }}
                                                                                {{ assignee.name }}</strong>
                                                                            <br>
                                                                            <small class="text-muted">{{
                                                                                    assignee.email
                                                                                }}</small>
                                                                        </div>
                                                                    </div>
                                                                </div>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="card-footer d-flex justify-content-between align-items-center">
                                            <span class="text-success">Finished</span>
                                            <button @click="markAsNotFinished(todo)" class="btn btn-sm btn-warning">Mark
                                                as Not Finished
                                            </button>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import axios from "axios";

export default {
    name: "TodosView",
    data() {
        return {
            todos: [], // List of all todos fetched from the server
            filters: {
                title: "", // Filter todos by title
            },
            sortCriteria: "title",
            sortDirection: "asc",
            finishedTodosVisible: false, // Tracks visibility of finished todos
        };
    },
    created() {
        this.fetchTodos();
        this.startPolling();
    },
    computed: {
        filteredAndSortedTodos() {
            // Filter and sort todos based on the user's input
            return this.todos
                .filter(todo =>
                    todo.title.toLowerCase().includes(this.filters.title.toLowerCase())
                )
                .sort((a, b) => {
                    const modifier = this.sortDirection === "asc" ? 1 : -1;
                    if (this.sortCriteria === "title") {
                        return a.title.localeCompare(b.title) * modifier;
                    } else if (this.sortCriteria === "dueDate") {
                        return (a.dueDate - b.dueDate) * modifier;
                    }
                    return 0;
                });
        },
    },
    methods: {
        // Returns the appropriate badge class for the todo category
        categoryBadgeClass(category) {
            switch (category) {
                case "work":
                    return "bg-primary";
                case "private":
                    return "bg-success";
                case "urgent":
                    return "bg-danger";
                default:
                    return "bg-secondary";
            }
        },
        // Fetches all todos from the server
        async fetchTodos() {
            try {
                const response = await axios.get("http://localhost:8080/api/v1/todos");
                this.todos = response.data;
            } catch (error) {
                console.error("Error fetching todos:", error);
                this.$emit("send-toast", "Failed to fetch todos. Please try again.", 0);
            }
        },
        // Poll the server every 3 seconds to keep todos updated
        startPolling() {
            setInterval(() => {
                this.fetchTodos();
            }, 3000);
        },
        // Marks a todo as finished
        async markAsFinished(todo) {
            try {
                await axios.put(`http://localhost:8080/api/v1/todos/${todo.id}`, {
                    ...todo,
                    finished: true,
                });
                await this.fetchTodos(); // Refresh todos after update
                this.$emit("send-toast", "Marked as finished", 1);
            } catch (error) {
                console.error("Error marking todo as finished:", error);
                this.$emit("send-toast", "Failed to mark todo as finished. Please try again.", 0);
            }
        },
        // Marks a todo as not finished
        async markAsNotFinished(todo) {
            try {
                await axios.put(`http://localhost:8080/api/v1/todos/${todo.id}`, {
                    ...todo,
                    finished: false,
                });
                await this.fetchTodos(); // Refresh todos after update
                this.$emit("send-toast", "Marked as not finished", 1);
            } catch (error) {
                console.error("Error marking todo as not finished:", error);
                this.$emit("send-toast", "Failed to mark todo as not finished. Please try again.", 0);
            }
        },
        // Toggles the visibility of finished todos
        toggleFinishedTodos() {
            this.finishedTodosVisible = !this.finishedTodosVisible;
        },
        // Downloads todos as a CSV file
        async downloadCSV() {
            try {
                const response = await axios.get(`http://localhost:8080/api/v1/csv-downloads/todos`, {
                    responseType: "blob", // Ensures the response is treated as binary
                });

                // Create a Blob and download the file
                const blob = new Blob([response.data], {type: "text/csv"});
                const url = window.URL.createObjectURL(blob);
                const link = document.createElement("a");
                link.href = url;
                link.setAttribute("download", "todos.csv");
                document.body.appendChild(link);
                link.click();
                link.remove();

                this.$emit("send-toast", "CSV exported successfully!", 1);
            } catch (error) {
                console.error("Error downloading CSV:", error);
                this.$emit("send-toast", "Failed to export CSV. Please try again.", 0);
            }
        },
    },
};
</script>

<style scoped>
.container {
    max-width: 70em;
}

.card {
    border: 1px solid #ddd;
    margin-bottom: 10px;
}

.card-footer {
    font-size: 0.9rem;
    font-weight: bold;
}

h6 {
    font-size: 1rem;
    margin-bottom: 0.5rem;
}

h1 {
    font-weight: bold;
}
</style>
