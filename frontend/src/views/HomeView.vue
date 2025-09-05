<template>
    <!--Project Structure-->
    <div class="container">
        <br>
        <div class="row text-center">
            <div class="col-lg-6 separation-line d-flex flex-column align-items-center justify-content-center">
                <h2 class="text-center mb-2">ToDo App</h2>
                <div class="w-75">
                    <p>
                        With this app, you can easily manage your tasks and team
                        members. Add, edit, and organize everything to keep your work simple and efficient.
                    </p>
                </div>
            </div>
            <div class="col-lg-6 d-flex flex-column align-items-center justify-content-center">
                <div class="card w-100 border-0">
                    <div class="card-body border-0">
                        <ul class="list-group">
                            <li class="list-group-item border-0">
                                <strong><h4>Home</h4></strong>
                                <span class="text-muted">Path: /</span>
                                <div class="mt-2">
                                    <router-link to="/" class="btn btn-primary btn-sm">Go to Home</router-link>
                                </div>
                                <hr class="border border-muted border-1 opacity-50">
                            </li>
                            <li class="list-group-item border-0">
                                <strong><h4>Assignees</h4></strong>
                                <ul class="list-group mt-2">
                                    <li class="list-group-item border-0">
                                        <strong>View Assignees</strong>
                                        <br/>
                                        <span class="text-muted">Path: /assignees</span>
                                        <div class="mt-2">
                                            <router-link to="/assignees" class="btn btn-secondary btn-sm">Manage
                                                Assignees
                                            </router-link>
                                        </div>
                                    </li>
                                    <li class="list-group-item border-0">
                                        <strong>Create Assignee</strong>
                                        <br/>
                                        <span class="text-muted">Path: /assignees/create</span>
                                        <div class="mt-2">
                                            <router-link to="/assignees/create" class="btn btn-primary btn-sm">Add
                                                Assignee
                                            </router-link>
                                        </div>
                                    </li>
                                </ul>
                            </li>
                            <hr class="border border-muted border-1 opacity-50">
                            <li class="list-group-item border-0">
                                <strong><h4>ToDos</h4></strong>
                                <ul class="list-group mt-2">
                                    <li class="list-group-item border-0">
                                        <strong>View Todos</strong>
                                        <br/>
                                        <span class="text-muted">Path: /todos</span>
                                        <div class="mt-2">
                                            <router-link to="/todos" class="btn btn-secondary btn-sm">View Todos
                                            </router-link>
                                        </div>
                                    </li>
                                    <li class="list-group-item border-0">
                                        <strong>Create Todo</strong>
                                        <br/>
                                        <span class="text-muted">Path: /todos/create</span>
                                        <div class="mt-2">
                                            <router-link to="/todos/create" class="btn btn-primary btn-sm">Create Todo
                                            </router-link>
                                        </div>
                                    </li>
                                </ul>
                            </li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
export default {
    name: "LandingPageView"
};
</script>

<style scoped>
.container {
    max-width: 70em;
}


@media (min-width: 992px) {
    .separation-line {
        border-right: 2px solid #ddd;
    }
}
</style>
