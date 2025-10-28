## AI Code Translator
A full-stack web application that converts code from one language to another using Google Gemini AI.

## Description
AI Code Translator helps you convert source code automatically between Java, Python, JavaScript, TypeScript, and other major programming languages. It features a Vue 3 frontend, a Spring Boot backend, and integrates with the Google Gemini API for accurate AI-generated code translations. Type your code, select source and target languages, and get instant conversion and explanations.

## Features
Translate code between popular programming languages

Clean, intuitive UI in Vue 3 + Vite

Fast, scalable Spring Boot backend

Uses Google Gemini AI model for code translation/explanation

Docker-ready deployment

Secure handling of API keys

## Table of Contents

Installation

Usage

Configuration

Security

Project Structure

Contributing

License

## Installation

## Prerequisites
Java 21+

Node.js 18+ and npm

Google Gemini API Key (sign up at Google Cloud Platform)

Clone the repository
text
git clone https://github.com/<username>/ai-code-translator.git
cd ai-code-translator

## Backend Setup
text
cd backend
cp src/main/resources/application.properties.example src/main/resources/application.properties
# Edit application.properties and add your Gemini API key
mvn clean install
mvn spring-boot:run
# Or: java -jar target/ai-code-translator-*.jar
Backend will be available at http://localhost:8080

## Frontend Setup
text
cd frontend
npm install
npm run dev
Frontend will run on http://localhost:5173

## Usage
Open the frontend in your browser (http://localhost:5173)

Paste your code (e.g., Java, Python)

Select source and target language

Click Translate Code to see instant conversion and explanation

You can also try backend endpoints directly:

## text
curl http://localhost:8080/api/translate/health
curl -X POST http://localhost:8080/api/translate \
  -H "Content-Type: application/json" \
  -d '{"code":"print(\"hello\")","sourceLanguage":"Python","targetLanguage":"Java"}'

## Configuration
All secrets (API keys) stored in application.properties or environment variables; never commit real API keys.

Edit vite.config.js in the frontend if you need to change dev server ports or API proxy.

## Security
Critical: Do NOT commit your real Gemini API key. Use .env and/or application.properties (excluded in .gitignore).

Backend and frontend secrets should be managed locally.

## Project Structure
text
ai-code-translator/
├── backend/
│   ├── src/main/java/com/translator/...
│   ├── pom.xml
│   └── Dockerfile
├── frontend/
│   ├── src/
│   ├── node_modules/
│   ├── vite.config.js
│   └── Dockerfile
├── .gitignore
├── README.md

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you’d like to change.

Fork this repo

Create your feature branch (git checkout -b feature/my-feature)

Commit your changes (git commit -am 'Add awesome feature')

Push to the branch (git push origin feature/my-feature)

Create a new Pull Request