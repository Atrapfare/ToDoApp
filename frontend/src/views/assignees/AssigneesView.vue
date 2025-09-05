<template>
    <div class="container my-5">
        <h1 class="mb-4 text-center">Assignees</h1>
        <div v-if="assignees.length === 0" class="alert alert-warning text-center">
            No assignees found
        </div>
        <ul v-else class="list-group">
            <li v-for="assignee in assignees" :key="assignee.id"
                class="list-group-item d-flex justify-content-between align-items-center">
                <div>
                    <h5 class="mb-1">{{ assignee.prename }} {{ assignee.name }}</h5>
                    <small class="text-muted">{{ assignee.email }}</small>
                </div>
                <div class="d-flex align-items-center">
                    <span class="badge bg-success rounded-pill me-3">ID: {{ assignee.id }}</span>
                    <router-link :to="`/assignees/edit/${assignee.id}`" class="btn btn-sm btn-primary">Edit
                    </router-link>
                </div>
            </li>
        </ul>
    </div>
</template>

<script>
import axios from "axios";

export default {
    name: "AssigneesView",
    data() {
        return {
            assignees: [], // Array to hold the list of assignees
        };
    },
    created() {
        this.fetchAssignees(); // Fetch assignees when the component is created
        this.startPolling(); // Start polling to keep the list updated
    },
    methods: {
        // Method to fetch the list of assignees from the API
        async fetchAssignees() {
            try {
                const response = await axios.get("http://localhost:8080/api/v1/assignees");
                this.assignees = response.data; // Update the assignees list with the API response
            } catch (error) {
                console.error("Error fetching assignees:", error);
            }
        },
        // Method to start polling the API for updates at regular intervals
        startPolling() {
            setInterval(() => {
                this.fetchAssignees(); // Re-fetch the assignees every 3 second
            }, 3000);
        },
    },
};
</script>

<style scoped>
.container {
    max-width: 70em;
}

.list-group-item {
    border: 1px solid #ddd;
}

.badge {
    font-size: 0.9rem;
    background-color: #28a745;
}

.btn-primary {
    background-color: #007bff;
    border-color: #007bff;
}

.btn-primary:hover {
    background-color: #0056b3;
    border-color: #004085;
}

h1 {
    font-weight: bold;
}
</style>
