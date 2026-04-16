# Roundtable AI

Roundtable AI is an innovative multi-agent discussion platform that facilitates intelligent group conversations on complex topics. By leveraging multiple AI agents with specialized roles (such as Researcher, Critic, Devil's Advocate, Synthesizer, and Moderator), the system enables rich, balanced discussions that incorporate diverse perspectives and real-time document retrieval via Retrieval-Augmented Generation (RAG).

## Features

- **Multi-Agent Discussions**: Engage with specialized AI agents that bring unique viewpoints to the conversation
- **Real-time Moderation**: Intelligent moderation system that manages turn-taking and discussion flow
- **Document Integration**: Upload and retrieve relevant information from documents using RAG technology
- **Session Management**: Create, manage, and persist discussion sessions
- **Web-based UI**: User-friendly Streamlit interface for easy interaction
- **FastAPI Backend**: Robust REST API for scalable operations
- **Vector Database**: ChromaDB integration for efficient document storage and retrieval

## Architecture

The application consists of several key components:

### Backend (FastAPI)
- **API Layer**: RESTful endpoints for sessions, documents, discussions, and control
- **Core Logic**: Agent orchestration, discussion management, and moderation
- **LLM Integration**: Router for various language model providers
- **Memory System**: Short-term, long-term, and scratchpad memory management
- **RAG System**: Document ingestion, vector storage, and retrieval
- **Database**: SQLite-based data persistence

### Frontend (Streamlit)
- Interactive web interface for creating discussions
- Real-time display of agent responses
- Document upload and management
- Session history and analytics

### Data Layer
- ChromaDB for vector embeddings
- SQLite for application data
- Document storage system

## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/roundtable-ai.git
   cd roundtable-ai
   ```

2. Install dependencies:
   ```bash
   pip install -r requirements.txt
   ```

3. Set up the database:
   ```bash
   python backend/db/init_db.py
   ```

4. Configure your LLM provider in the appropriate configuration files.

## Usage

1. Start the backend server:
   ```bash
   uvicorn backend.main:app --host 0.0.0.0 --port 8100
   ```

2. Launch the UI:
   ```bash
   streamlit run ui/app.py
   ```

3. Open your browser to `http://localhost:8501` to access the Roundtable AI interface.

4. Create a new discussion session, upload relevant documents, and start the multi-agent conversation!

## API Documentation

The FastAPI backend provides comprehensive API documentation at `http://localhost:8100/docs` when running.

## Configuration

- LLM providers can be configured in `backend/llm/provider.py`
- System prompts for agents are located in `backend/prompts/`
- Database configuration in `backend/db/`

## Contributing

We welcome contributions! Please:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For questions or issues, please open an issue on GitHub or contact the maintainers.