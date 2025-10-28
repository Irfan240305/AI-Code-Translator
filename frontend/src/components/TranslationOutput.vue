<template>
  <div class="translation-output">
    <div class="output-header">
      <h3>{{ title }}</h3>
      <button 
        v-if="code" 
        @click="copyCode" 
        class="copy-btn"
      >
        📋 {{ copied ? 'Copied!' : 'Copy' }}
      </button>
    </div>
    
    <pre v-if="code" class="code-display"><code>{{ code }}</code></pre>
    
    <div v-else-if="loading" class="loading-state">
      <div class="spinner"></div>
      <p>Processing...</p>
    </div>
    
    <div v-else class="empty-state">
      <p>{{ emptyMessage }}</p>
    </div>
  </div>
</template>

<script>
import { ref } from 'vue'

export default {
  name: 'TranslationOutput',
  props: {
    code: String,
    loading: Boolean,
    title: {
      type: String,
      default: 'Output'
    },
    emptyMessage: {
      type: String,
      default: 'No output yet'
    }
  },
  setup(props) {
    const copied = ref(false)
    
    const copyCode = () => {
      navigator.clipboard.writeText(props.code)
      copied.value = true
      setTimeout(() => {
        copied.value = false
      }, 2000)
    }
    
    return { copied, copyCode }
  }
}
</script>

<style scoped>
.output-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.code-display {
  width: 100%;
  min-height: 400px;
  padding: 20px;
  background: #282c34;
  color: #abb2bf;
  border-radius: 12px;
  overflow-x: auto;
  font-family: 'Courier New', monospace;
}

.copy-btn {
  padding: 8px 16px;
  background: #4caf50;
  color: white;
  border: none;
  border-radius: 6px;
  cursor: pointer;
}

.loading-state, .empty-state {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 300px;
  color: #999;
}

.spinner {
  width: 40px;
  height: 40px;
  border: 4px solid #f3f3f3;
  border-top: 4px solid #667eea;
  border-radius: 50%;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}
</style>
