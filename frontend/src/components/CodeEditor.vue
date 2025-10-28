<template>
  <div class="code-editor">
    <textarea
      :value="modelValue"
      @input="$emit('update:modelValue', $event.target.value)"
      :placeholder="placeholder"
      :disabled="disabled"
      class="code-textarea"
    ></textarea>
  </div>
</template>

<script>
export default {
  name: 'CodeEditor',
  props: {
    modelValue: String,
    placeholder: {
      type: String,
      default: 'Enter your code here...'
    },
    disabled: {
      type: Boolean,
      default: false
    }
  },
  emits: ['update:modelValue']
}
</script>

<style scoped>
.code-textarea {
  width: 100%;
  min-height: 400px;
  padding: 20px;
  border: 2px solid #e0e0e0;
  border-radius: 12px;
  font-family: 'Courier New', monospace;
  font-size: 14px;
  resize: vertical;
}

.code-textarea:focus {
  outline: none;
  border-color: #667eea;
}
</style>
