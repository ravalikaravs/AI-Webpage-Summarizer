# PageMind – AI Webpage Summarizer

PageMind is an AI-powered web application that converts lengthy webpage content into clear, concise summaries. Users simply enter a webpage URL, and the application extracts its content and generates a summary using Google's Gemini AI.

## Live Demo

**Frontend:** https://ai-webpage-summarizer.netlify.app/

**Backend API:** https://ai-webpage-backend.onrender.com/ai-summarizer

## Features

- Summarizes webpage content using Gemini AI.
- Extracts readable text from webpages.
- Accepts HTTP and HTTPS URLs.
- Validates user input before processing.
- Displays loading and error messages.
- Renders summaries with Markdown formatting.

## Tech Stack

**Frontend**
- React
- Vite
- JavaScript
- CSS
- React Markdown

**Backend**
- Java 21
- Spring Boot
- Spring Web
- Jsoup
- Maven

**AI Integration**
- Google Gemini Developer API

**Deployment**
- Netlify – Frontend
- Render – Backend

## Project Structure

```text
AI-Webpage-Summarizer/
├── backend/
│   └── aisummarizer/
│       └── aisummarizer/
└── frontend/
    ├── src/
    ├── public/
    └── package.json
```

## Prerequisites

- Java 21
- Node.js and npm
- Google Gemini API key

## Backend Setup

1. Clone the repository.
2. Navigate to the Spring Boot project directory:

```bash
cd backend/aisummarizer/aisummarizer
```

3. Configure your Gemini API key as an environment variable named `GEMINI_API_KEY`.

4. Run the Spring Boot application:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```bash
mvnw.cmd spring-boot:run
```

The backend runs at:

`http://localhost:8080`

## Frontend Setup

1. Navigate to the frontend directory:

```bash
cd frontend
```

2. Install dependencies:

```bash
npm install
```

3. Start the development server:

```bash
npm run dev
```

The frontend runs at:

`http://localhost:5173`

## API Endpoint

**POST** `/ai-summarizer`

Request body:

```json
{
  "url": "https://example.com"
}
```

The API returns the generated summary.

## Environment Variables

The backend requires the following environment variable:

| Variable | Description |
|---|---|
| `GEMINI_API_KEY` | Google Gemini API key |

**Note:** Never commit API keys or other sensitive credentials to GitHub.

## How It Works

1. The user enters a webpage URL in the frontend.
2. The frontend sends the URL to the Spring Boot backend.
3. Jsoup fetches the webpage and extracts its readable content.
4. The extracted content is sent to the Gemini API.
5. Gemini generates a concise summary.
6. The backend returns the summary to the frontend.
7. The frontend displays the result.

## Deployment

- The frontend is deployed on Netlify.
- The backend is deployed on Render.
- The Gemini API key is configured as an environment variable on the backend.

## Author

Durga Ravalika Barma
