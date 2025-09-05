<template>
    <div v-if="visible" class="toast-message" :class="[customClass]">
        {{ message }}
    </div>
</template>

<script>
export default {
    props: {
        message: {
            type: String,
            required: true,
        },
        customClass: {
            type: String,
            default: 'bg-success',
        },
    },
    data() {
        return {
            visible: false,
        };
    },
    mounted() {
        this.showToast();
    },
    methods: {
        showToast() {
            this.visible = true;
            setTimeout(() => {
                this.visible = false;
            }, 3000);
        },
    },
};
</script>

<style scoped>
.toast-message {
    position: fixed;
    top: 1rem;
    right: 1rem;
    color: white;
    padding: 1rem;
    border-radius: 0.5rem;
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    z-index: 2000;
}
</style>
