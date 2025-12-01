<template>
  <div v-if="isVisible" class="fixed inset-0 bg-black/50 flex items-center justify-center z-50" @click.self="close">
    <div class="bg-[var(--background-color)] rounded-2xl w-full relative overflow-hidden max-h-[90vh] mx-4"
      :class="[{ 'p-6': paddingContent }, maxWidth, { 'md:mx-0': maxWidth == 'max-w-xl' }, { 'md:mx-3': maxWidth != 'max-w-xl' }]">
      <button v-if="showCloseButton" class="absolute top-4 right-4 w-5 h-5" @click="close">
        <img src="/images/icons/close.svg" alt="close" class="h-5" />
      </button>
      <slot></slot>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  isVisible: Boolean,
  showCloseButton: Boolean,
  paddingContent: Boolean,
  maxWidth: {
    type: String,
    default: 'max-w-xl',
  }
})
const emit = defineEmits(['close'])

function close() {
  document.body.style.overflow = '';
  emit('close')
}
onMounted(() => {
  // document.body.style.overflow = 'hidden';
})

watch(() => props.isVisible, (newValue) => {
  if (newValue) {
    document.body.style.overflow = 'hidden';
  } else {
    document.body.style.overflow = '';
  }
})
</script>

<style scoped>
html,
body {
  overflow: hidden;
}
</style>