import axios from 'axios'

const API_BASE_URL = '/api/translate'

export const translationApi = {
  // Translate code
  async translateCode(sourceCode, sourceLanguage, targetLanguage) {
    try {
      const response = await axios.post(API_BASE_URL, {
        code: sourceCode,  // ✅ CHANGED: 'code' instead of 'sourceCode'
        sourceLanguage,
        targetLanguage
      })
      return response.data
    } catch (error) {
      console.error('Translation error:', error)
      throw new Error(error.response?.data?.error || error.response?.data?.message || 'Translation failed')
    }
  },

  // Get supported languages
  async getSupportedLanguages() {
    try {
      const response = await axios.get(`${API_BASE_URL}/languages`)
      return response.data
    } catch (error) {
      console.error('Language fetch error:', error)
      throw new Error('Failed to fetch languages')
    }
  },

  // Health check
  async healthCheck() {
    try {
      const response = await axios.get(`${API_BASE_URL}/health`)
      return response.data
    } catch (error) {
      console.error('Health check error:', error)
      throw new Error('Service unavailable')
    }
  }
}
