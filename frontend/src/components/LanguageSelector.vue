<template>
  <div class="language-selector">
    <select 
      :value="modelValue"
      @change="$emit('update:modelValue', $event.target.value)"
      class="select-dropdown"
    >
      <option v-for="lang in languages" :key="lang" :value="lang">
        {{ lang }}
      </option>
    </select>
  </div>
</template>

<script>
export default {
  name: 'LanguageSelector',
  props: {
    modelValue: String,
    languages: {
      type: Array,
      default: () => ['Java', 'Python', 'JavaScript']
    }
  },
  emits: ['update:modelValue']
}
</script>

<style scoped>
.select-dropdown {
  width: 100%;
  padding: 12px;
  border: 2px solid #e0e0e0;
  border-radius: 8px;
  font-size: 16px;
  background: white;
  cursor: pointer;
}

.select-dropdown:focus {
  outline: none;
  border-color: #667eea;
}
</style>
