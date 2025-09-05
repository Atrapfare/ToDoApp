<template>
    <div class="container my-5">
        <h1 class="mb-4 text-center">Create Assignee</h1>
        <form @submit.prevent="createAssignee">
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
                    <input
                        type="text"
                        id="emailPrefix"
                        class="form-control"
                        v-model="emailPrefix"
                        aria-label="Email Prefix"
                        required
                    />
                    <span class="input-group-text" id="basic-addon-email">uni-stuttgart.de</span>
                </div>
            </div>
            <button type="submit" class="btn btn-success">Create Assignee</button>
        </form>
    </div>
</template>

<script>
import axios from "axios";
import {ref} from "vue";
import {useRouter} from "vue-router";

export default {
    name: "CreateAssigneeView",
    setup(props, {emit}) {
        const router = useRouter();
        const assignee = ref({
            prename: "",
            name: "",
            email: "",
        });
        const emailPrefix = ref("");

        // email validation
        const isValidEmail = (email) => {
            const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\buni-stuttgart\.de$/;
            return emailRegex.test(email);
        };


        const createAssignee = async () => {
            assignee.value.email = `${emailPrefix.value}uni-stuttgart.de`;

            // validation client sided
            if (!isValidEmail(assignee.value.email)) {
                emit("send-toast", "Invalid email format. Please correct it.", 0);
                return;
            }

            try { // try to push the assignee
                await axios.post("http://localhost:8080/api/v1/assignees", assignee.value);
                emit("send-toast", "Assignee created successfully", 1);
                await router.push("/assignees");
            } catch (error) {
                emit("send-toast", "An unexpected error occurred. Please try again later.", 0);
            }
        };

        return {
            assignee,
            createAssignee,
            emailPrefix,
        };
    },
};
</script>

<style scoped>
.container {
    max-width: 50em;
}
</style>
