<template>
    <div class="container my-5">
        <h1 class="mb-4 text-center">Edit Assignee</h1>
        <form @submit.prevent="updateAssignee">
            <div class="mb-3">
                <label for="prename" class="form-label">Prename</label>
                <input
                    type="text"
                    id="prename"
                    class="form-control"
                    v-model="assignee.prename"
                    required
                />
            </div>
            <div class="mb-3">
                <label for="name" class="form-label">Name</label>
                <input
                    type="text"
                    id="name"
                    class="form-control"
                    v-model="assignee.name"
                    required
                />
            </div>
            <div class="mb-3">
                <label for="email" class="form-label">Email</label>
                <div class="input-group">
                    <span class="input-group-text" id="basic-addon-email">@</span>
                    <input
                        type="email"
                        id="email"
                        class="form-control"
                        v-model="assignee.email"
                        aria-label="Email"
                        aria-describedby="basic-addon-email"
                        required
                    />
                </div>
            </div>
            <div class="d-flex justify-content-between">
                <button type="button" class="btn btn-danger" @click="deleteAssignee">Delete</button>
                <button type="submit" class="btn btn-primary">Save Changes</button>
            </div>
        </form>
    </div>
</template>

<script>
import axios from "axios";
import {onMounted, ref} from "vue";
import {useRoute, useRouter} from "vue-router";

export default {
    name: "EditAssigneeView",
    setup(props, {emit}) {
        const route = useRoute();
        const router = useRouter();
        const assignee = ref({
            id: null,
            prename: "",
            name: "",
            email: "",
        });

        // email validation
        const isValidEmail = (email) => {
            const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\buni-stuttgart\.de$/;
            return emailRegex.test(email);
        };


        // get assignee data
        const fetchAssignee = async () => {
            try {
                const response = await axios.get(
                    `http://localhost:8080/api/v1/assignees/${route.params.id}`
                );
                assignee.value = response.data;
            } catch (error) {
                console.error("Error fetching assignee:", error);
                emit("send-toast", "Failed to fetch assignee. Please try again.", 0);
            }
        };

        // update assignee
        const updateAssignee = async () => {
            if (!isValidEmail(assignee.value.email)) {
                emit("send-toast", "Invalid email format. Please correct it.", 0);
                return;
            }

            try {
                await axios.put(
                    `http://localhost:8080/api/v1/assignees/${assignee.value.id}`,
                    assignee.value
                );
                emit("send-toast", "Assignee updated successfully", 1);
                await router.push("/assignees");
            } catch (error) {
                if (error.response && error.response.status === 400) {
                    emit("send-toast", "Failed to update assignee. Invalid input.", 0);
                } else {
                    emit("send-toast", "An unexpected error occurred. Please try again later.", 0);
                }
            }
        };

        // delete assignee
        const deleteAssignee = async () => {
            try {
                await axios.delete(
                    `http://localhost:8080/api/v1/assignees/${assignee.value.id}`
                );
                emit("send-toast", "Assignee deleted successfully", 1);
                await router.push("/assignees");
            } catch (error) {
                console.error("Error deleting assignee:", error);
                emit("send-toast", "Failed to delete assignee. Please try again.", 0);
            }
        };

        onMounted(fetchAssignee);

        return {
            assignee,
            updateAssignee,
            deleteAssignee,
        };
    },
};
</script>


<style scoped>
.container {
    max-width: 50em;
}
</style>
