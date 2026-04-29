# Mini Search Engine

A lightweight, local file search engine built with Java Spring Boot, featuring an inverted index, TF-IDF ranking, autocomplete suggestions, and a simple web interface. Perfect for searching through text files in a directory.

## Features

- **Inverted Index**: Efficient indexing of documents for fast search.
- **TF-IDF Ranking**: Ranks search results based on term frequency and inverse document frequency.
- **Autocomplete**: Trie-based suggestions for query prefixes.
- **LRU Cache**: Caches search results to improve performance for repeated queries.
- **Web Interface**: Simple HTML/CSS/JavaScript frontend for easy interaction.
- **File Support**: Scans `.txt`, `.md`, `.java`, and `.csv` files.
- **REST API**: Provides endpoints for search, autocomplete, and statistics.

## Technologies Used

- **Backend**: Java 21, Spring Boot 3.2.5
- **Data Structures**: Inverted Index, Trie, LRU Cache
- **Frontend**: HTML5, CSS3, JavaScript (Vanilla)
- **Build Tool**: Maven 3.9+
- **Libraries**:
  - Apache Commons Text 1.10.0
  - Apache Tika 2.9.1 (for text extraction)

## Prerequisites

- Java 21 (JDK) - Note: Spring Boot 3.2.5 supports up to Java 21
- Maven 3.9+ (for building and running)

## Installation and Setup

1. **Clone the repository** (if applicable) or ensure the project is in your workspace.

2. **Navigate to the project directory**:
   ```bash
   cd mini_search_engine
   ```

3. **Build and Package the application**:
   This compiles the code and packages it into an executable JAR file.
   ```bash
   mvn clean package
   ```

4. **Run the application**:
   Start the compiled executable JAR file:
   ```bash
   java -jar target/mini-search-engine-0.0.1-SNAPSHOT.jar
   ```
   *Alternatively, for quick development startups without building a `.jar`, you can use `mvn spring-boot:run`.*
   *Note: Ensure Java 21 is set as the default JDK or set `JAVA_HOME` to your Java 21 installation.*

5. **Access the web interface**:
   Open your browser and go to `http://localhost:8080`.

## Usage

### Adding Data

Place your text files (`.txt`, `.md`, `.java`, `.csv`) in the `data/` folder. The application will automatically index them on startup.

Example data files are already provided in the `data/` directory.

### Searching

- Use the search box on the web interface to enter queries.
- Results are displayed with relevance scores and snippets.
- Autocomplete suggestions appear as you type.

### API Endpoints

The application provides a REST API for programmatic access:

- **GET /api/search?q={query}**
  - Searches for documents containing the query terms.
  - Returns a list of `SearchResult` objects with document info, score, and snippet.

- **GET /api/autocomplete?prefix={prefix}**
  - Provides autocomplete suggestions for the given prefix.
  - Returns a list of strings.

- **GET /api/stats**
  - Returns statistics about the index: number of documents, vocabulary size, cache size.

Example API call:
```bash
curl "http://localhost:8080/api/search?q=java"
```

## Project Structure

```
mini_search_engine/
├── src/
│   ├── main/
│   │   ├── java/com/project/
│   │   │   ├── Application.java              # Main Spring Boot application
│   │   │   ├── controller/
│   │   │   │   └── SearchController.java     # REST API endpoints
│   │   │   ├── ds/
│   │   │   │   ├── InvertedIndex.java        # Inverted index implementation
│   │   │   │   ├── LRUCache.java             # LRU cache for results
│   │   │   │   └── Trie.java                 # Trie for autocomplete
│   │   │   ├── model/
│   │   │   │   ├── DocumentInfo.java         # Document metadata
│   │   │   │   └── SearchResult.java         # Search result model
│   │   │   ├── service/
│   │   │   │   ├── CacheService.java         # (If separate)
│   │   │   │   ├── IndexService.java         # Indexing and autocomplete
│   │   │   │   └── SearchService.java        # Search logic
│   │   │   └── util/
│   │   │       └── Tokenizer.java            # Text tokenization
│   │   └── resources/
│   │       └── static/
│   │           ├── index.html                # Main web page
│   │           ├── script.js                 # Frontend JavaScript
│   │           └── style.css                 # Stylesheet
│   └── test/                                 # Unit tests
├── data/                                     # Directory for text files
├── pom.xml                                   # Maven configuration
└── README.md                                 # This file
```

## How It Works

1. **Indexing**: On startup, the application scans the `data/` folder, tokenizes the text, and builds an inverted index mapping terms to documents.

2. **Search**: Queries are tokenized, and the inverted index is used to find matching documents. TF-IDF scores are calculated for ranking.

3. **Autocomplete**: A Trie data structure stores terms for prefix-based suggestions.

4. **Caching**: Recent search results are cached using an LRU cache to speed up repeated queries.

5. **Frontend**: The web interface uses JavaScript to call the API and display results dynamically.

## Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature-name`.
3. Make your changes and add tests.
4. Run tests: `mvn test`.
5. Commit your changes: `git commit -am 'Add feature'`.
6. Push to the branch: `git push origin feature-name`.
7. Submit a pull request.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- Inspired by basic information retrieval concepts.
- Uses Apache Tika for robust text extraction from various file formats.
