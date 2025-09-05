<template>
    <footer class="footer bg-light py-2">
        <div class="container text-center">
            <span
                class="text-muted">&copy; Dominik Knaup - st187468@uni-stuttgart.de - 3721438 - Programmentwicklung II</span>
        </div>
    </footer>
</template>

<script>
export default {
    name: "FooterComponent",
};
</script>

<style scoped>
.footer {
    position: fixed;
    bottom: 0;
    left: 0;
    width: 100%;
    border-top: 1px solid #e7e7e7;
    z-index: 1000;
}
</style>
