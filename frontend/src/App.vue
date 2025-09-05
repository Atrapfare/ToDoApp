<script setup>
import {ref} from 'vue';
import {RouterView} from 'vue-router'; // Used to render the current route's component
import Navbar from '@/components/NavbarComponent.vue'; // Navbar component
import Footer from '@/components/FooterComponent.vue'; // Footer component
import Toast from '@/components/ToastComponent.vue'; // Toast notification component

// Reactive variable to hold the toast message
const toastMessage = ref('');
// Reactive variable to control the visibility of the toast
const showToast = ref(false);
// Reactive variable to control the toast's appearance based on its status
const toastClass = ref('bg-success');

// Function to display toast messages
const handleToastMessage = (message, status) => {
    toastMessage.value = message; // Set the toast message
    toastClass.value = status === 1 ? 'bg-success' : 'bg-danger'; // Set the toast class based on status
    showToast.value = true; // Show the toast
    setTimeout(() => {
        showToast.value = false; // Hide the toast after 3 seconds
    }, 3000);
};
</script>

<template>
    <Toast v-if="showToast" :message="toastMessage" :class="toastClass"/>

    <Navbar/>

    <div class="container mt-5">
        <RouterView @send-toast="handleToastMessage"/>
    </div>

    <Footer/>
</template>
