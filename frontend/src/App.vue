<template>
  <div class="app">
    <header class="header">
      <h1>🤖 AI Code Translator</h1>
      <p>Powered by Google Gemini AI</p>
    </header>
    
    <main class="main-content">
      <div class="translator-container">
        <div class="input-section">
          <div class="controls">
            <select v-model="sourceLanguage" class="language-select">
              <option v-for="lang in languages" :key="lang" :value="lang">
                {{ lang }}
              </option>
            </select>
            <button @click="swapLanguages" class="swap-button">⇄</button>
            <select v-model="targetLanguage" class="language-select">
              <option v-for="lang in languages" :key="lang" :value="lang">
                {{ lang }}
              </option>
            </select>
          </div>
          
          <textarea
            v-model="sourceCode"
            class="code-input"
            placeholder="Paste your code here..."
            :disabled="loading"
          ></textarea>
          
          <button 
            @click="translateCode" 
            class="translate-button"
            :disabled="loading || !sourceCode"
          >
            {{ loading ? 'Translating...' : '✨ Translate Code' }}
          </button>
        </div>
        
        <div class="output-section">
          <div class="output-header">
            <h3>Translated Code</h3>
            <button 
              v-if="translatedCode" 
              @click="copyToClipboard" 
              class="copy-button"
            >
              📋 Copy
            </button>
          </div>
          
          <pre v-if="translatedCode" class="code-output"><code>{{ translatedCode }}</code></pre>
          
          <div v-else-if="loading" class="loading-state">
            <div class="spinner"></div>
            <p>Translating your code...</p>
          </div>
          
          <div v-else class="empty-state">
            <p>Your translated code will appear here</p>
          </div>
          
          <div v-if="explanation" class="explanation">
            <h4>📝 Explanation:</h4>
            <p>{{ explanation }}</p>
          </div>
          
          <div v-if="error" class="error-message">
            ⚠️ {{ error }}
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import axios from 'axios'

export default {
  name: 'App',
  setup() {
    const languages = ref(['Java', 'Python', 'JavaScript', 'TypeScript', 'C++'])
    const sourceLanguage = ref('Java')
    const targetLanguage = ref('Python')
    const sourceCode = ref('')
    const translatedCode = ref('')
    const explanation = ref('')
    const loading = ref(false)
    const error = ref('')
    
    const translateCode = async () => {
      if (!sourceCode.value.trim()) {
        error.value = 'Please enter some code to translate'
        return
      }
      
      loading.value = true
      error.value = ''
      translatedCode.value = ''
      explanation.value = ''
      
      try {
        const response = await axios.post('/api/translate', {
          code: sourceCode.value,
          sourceLanguage: sourceLanguage.value,
          targetLanguage: targetLanguage.value
        })
        
        if (response.data.success) {
          translatedCode.value = response.data.translatedCode
          explanation.value = response.data.explanation
        } else {
          error.value = response.data.error
        }
      } catch (err) {
        error.value = 'Translation failed. Please try again.'
      } finally {
        loading.value = false
      }
    }
    
    const swapLanguages = () => {
      [sourceLanguage.value, targetLanguage.value] = [targetLanguage.value, sourceLanguage.value]
    }
    
    const copyToClipboard = () => {
      navigator.clipboard.writeText(translatedCode.value)
      alert('Code copied to clipboard!')
    }
    
    return {
      languages,
      sourceLanguage,
      targetLanguage,
      sourceCode,
      translatedCode,
      explanation,
      loading,
      error,
      translateCode,
      swapLanguages,
      copyToClipboard
    }
  }
}
</script>
