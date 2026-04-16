# Local Doc Bot

Arcanum is a local document intelligence assistant that indexes documents, builds retrieval-augmented context, and answers user questions via local LLMs (Ollama). It is designed for privacy and offline-first workflows.

## 📁 Repository structure

- `backend/`
  - `main.py`: FastAPI backend exposing chat, document upload, ask, and session management endpoints.
  - `db.py`: SQLAlchemy engine and session configuration (SQLite `data/app.db`).
  - `models.py`: SQLAlchemy ORM models (`Chat`, `Message`, `Document`, `BotMemory`).
  - `rag.py`: Embedding and vector store logic (document ingestion, retrieval, deletion).
  - `llm.py`: `ask_llm` and `ask_vision_llm` wrappers for Ollama text + vision models.
  - `memory.py`: global bot memory retrieval for prompt context.
  - `init_db.py`: create DB tables.
  - `init_bot_memory.py`: populate default bot memory in the DB.

- `ui/`
  - `app.py`: Streamlit interface for chat sessions, document upload, and question submission.

- `data/`
  - `chroma/`: persisted vector store files
  - `documents/`: uploaded documents
  - `images/`: temporary/high-resolution images from PDFs for OCR and vision queries

- `test.py`, `backend/test.py`, `test.txt` are placeholders in repo root.

## 🚀 Features

- Chat sessions with history and naming
- Document uploads (PDF/TXT/DOCX/PY/JAVA/CPP etc.)
- RAG embedding via `nomic-embed-text` (Ollama embeddings)
- Local vector store using Chroma with per-chat filtering
- PDF image OCR fallback via `pdf2image + pytesseract`
- Vision path for image-oriented questions using `llava`
- Global bot memory (behavior traits and rules)

## ⚙️ Setup (Linux)

1. Clone repository:
   ```bash
   git clone <repo-url>
   cd local_doc_bot
   ```

2. Create virtual environment and install dependencies:
   ```bash
   python -m venv .venv
   source .venv/bin/activate
   pip install --upgrade pip
   pip install fastapi uvicorn streamlit sqlalchemy langchain-community ollama chromadb pdf2image pytesseract requests
   ```

3. Install system packages (if not already installed):
   - `poppler-utils` (for `pdf2image` PDF conversion)
   - `tesseract-ocr` (OCR)

   Ubuntu example:
   ```bash
   sudo apt update
   sudo apt install -y poppler-utils tesseract-ocr
   ```

4. Start Ollama:
   - Make sure Ollama is installed and running.
   - Models required in Ollama: `llama3.1:8b`, `llava`, `nomic-embed-text` (for embeddings). 

5. Initialize database and bot memory:
   ```bash
   python backend/init_db.py
   python backend/init_bot_memory.py
   ```

## ▶️ Running the app

1. Start backend:
   ```bash
   uvicorn backend.main:app --reload --host 127.0.0.1 --port 8000
   ```

2. Open UI:
   ```bash
   streamlit run ui/app.py
   ```

3. In UI:
   - Create a new conversation.
   - Upload documents via drag-and-drop.
   - Ask questions in the chat input.

## 🧩 API endpoints (FastAPI)

- `POST /chat/new`: create chat
- `GET /chats`: list all chats
- `GET /chat/latest`: return most recent chat id
- `DELETE /chat/{chat_id}`: delete chat + messages/documents/vectors
- `GET /chat/{chat_id}/messages`: fetch messages
- `GET /chat/{chat_id}/documents`: list documents
- `POST /chat/{chat_id}/upload?file_path=...`: ingest file
- `POST /chat/{chat_id}/ask?question=...`: ask question

## 🧠 Workflow overview

1. Session created (DB chat row)
2. Document uploaded -> `rag.ingest_document`
   - Text-loaded with `TextLoader`/`PyPDFLoader`
   - Split into chunks
   - Embed via `OllamaEmbeddings` + store in Chroma with `chat_id` metadata
   - PDF pages converted to images + OCR fallback text indexing
3. User question -> `main.ask`
   - retrieve: `rag.retrieve_context` from Chroma
   - add chat history (last 6 messages)
   - include global bot memory from `memory.get_bot_memory`
   - conditional vision route on image-related keywords
   - prompt text and call `ask_llm`
   - store messages in DB

## 🛠 Notes

- All stored artifacts are local: `data/app.db`, Chroma contents under `data/chroma`, images under `data/images`.
- Chat history is preserved in SQLite and can be reused across sessions.
- Vision queries require existing images from PDFs and `llava` endpoint.
- Adjust `API` constant in `ui/app.py` for remote deployment.

## 📌 Troubleshooting

- If embeddings fail: ensure Ollama is reachable at `http://localhost:11434` and model name is available.
- If file upload fails: check path, ensure the backend and UI share same repo runtime working dir.
- If `sqlite` crashing due to concurrency: this is single-threaded by default for local dev.

---

Enjoy using the local document bot. Keep documents in `data/documents`, and each chat has isolated vector context via `chat_id` filtering.
