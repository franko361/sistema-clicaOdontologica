<template>
    <div class="relative overflow-x-hidden min-h-screen">
        <Header v-if="!isHomePage" style="margin-bottom: 56px"/>
        <div class="max-w-screen-2xl mx-auto">
            <div class="other slot">
                <slot />
            </div>
        </div>
        <Footer />
    </div>
</template>

<script setup>
import { useRoute } from 'vue-router';
import { ref, watch } from 'vue';

const route = useRoute();
const isHomePage = ref(route.path === '/');

watch(
    () => route.path,
    (path) => {
        isHomePage.value = path === '/';
    }
);
</script>