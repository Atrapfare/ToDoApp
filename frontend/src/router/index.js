import {createRouter, createWebHistory} from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import AssigneesView from "@/views/assignees/AssigneesView.vue";
import CreateAssigneeView from "@/views/assignees/CreateAssigneeView.vue";
import EditAssigneeView from "@/views/assignees/EditAssigneeView.vue";
import TodosView from "@/views/todos/TodosView.vue";
import CreateTodoView from "@/views/todos/CreateTodoView.vue";
import EditTodoView from "@/views/todos/EditTodoView.vue";


const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: '/',
            name: 'home',
            component: HomeView
        },
        {
            path: '/assignees',
            name: 'AssigneesView',
            component: AssigneesView
        },
        {
            path: '/assignees/create',
            name: 'createAssignees',
            component: CreateAssigneeView
        },
        {
            path: '/assignees/edit/:id',
            name: 'editAssignee',
            component: EditAssigneeView
        },
        {
            path: '/todos',
            name: 'todos',
            component: TodosView
        },
        {
            path: '/todos/create',
            name: 'createTodo',
            component: CreateTodoView
        },
        {
            path: '/todos/edit/:id',
            name: 'editTodoView',
            component: EditTodoView
        }
    ]
})

export default router
