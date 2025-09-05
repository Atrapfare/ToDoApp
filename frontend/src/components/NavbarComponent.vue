<template>
    <header>
        . <!--for margin top and bottom-->
        <nav class="navbar navbar-expand-lg bg-body-tertiary fixed-top shadow-sm">
            <div class="container-fluid">
                <a class="navbar-brand">
                    <RouterLink to="/">
                        <img alt="todo_app.png" height="24" width="30" src="@/assets/img/todo_app.png">
                    </RouterLink>
                </a>
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"
                        aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse" id="navbarNav">
                    <ul class="navbar-nav">
                        <!--All router links-->
                        <li class="nav-item">
                            <a class="nav-link active text-decoration-none text-dark">
                                <RouterLink to="/" class="text-reset text-decoration-none">Home</RouterLink>
                            </a>
                        </li>

                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle text-reset" href="#" role="button"
                               data-bs-toggle="dropdown" aria-expanded="false">
                                Assignees
                            </a>
                            <ul class="dropdown-menu">
                                <li>
                                    <a class="dropdown-item text-reset text-decoration-none">
                                        <RouterLink to="/assignees" class="text-reset text-decoration-none">All
                                            Assignees
                                        </RouterLink>
                                    </a>
                                </li>
                                <li>
                                    <a class="dropdown-item text-reset text-decoration-none">
                                        <RouterLink to="/assignees/create" class="text-reset text-decoration-none">
                                            Create Assignee
                                        </RouterLink>
                                    </a>
                                </li>
                            </ul>
                        </li>

                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle text-reset" href="#" role="button"
                               data-bs-toggle="dropdown" aria-expanded="false">
                                Todos
                            </a>
                            <ul class="dropdown-menu">
                                <li>
                                    <a class="dropdown-item text-reset text-decoration-none">
                                        <RouterLink to="/todos" class="text-reset text-decoration-none">All Todos
                                        </RouterLink>
                                    </a>
                                </li>
                                <li>
                                    <a class="dropdown-item text-reset text-decoration-none">
                                        <RouterLink to="/todos/create" class="text-reset text-decoration-none">Create
                                            Todo
                                        </RouterLink>
                                    </a>
                                </li>
                            </ul>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>
    </header>
</template>
<script>
export default {
    name: "Navbar"
};
</script>

<style scoped>
.nav-link {
    padding: 0.5rem 1rem;
}

.dropdown-item {
    background-color: transparent !important;
}

.dropdown-item:active, .dropdown-item:focus {
    background-color: transparent !important;
    box-shadow: none !important;
}
</style>
