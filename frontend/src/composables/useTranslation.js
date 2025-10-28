import { ref } from 'vue'
import { translationApi } from '../services/translationApi'

export function useTranslation() {
  const sourceCode = ref('')
  const translatedCode = ref('')
  const explanation = ref('')
  const loading = ref(false)
  const error = ref('')

  const translateCode = async (sourceLanguage, targetLanguage, additionalInstructions = '') => {
    if (!sourceCode.value.trim()) {
      error.value = 'Please enter some code to translate'
      return
    }

    loading.value = true
    error.value = ''
    translatedCode.value = ''
    explanation.value = ''

    try {
      const result = await translationApi.translateCode(
        sourceCode.value,
        sourceLanguage,
        targetLanguage,
        additionalInstructions
      )

      if (result.success) {
        translatedCode.value = result.translatedCode
        explanation.value = result.explanation
      } else {
        error.value = result.error || 'Translation failed'
      }
    } catch (err) {
      error.value = err.message || 'An error occurred during translation'
    } finally {
      loading.value = false
    }
  }

  const clearTranslation = () => {
    sourceCode.value = ''
    translatedCode.value = ''
    explanation.value = ''
    error.value = ''
  }

  return {
    sourceCode,
    translatedCode,
    explanation,
    loading,
    error,
    translateCode,
    clearTranslation
  }
}
