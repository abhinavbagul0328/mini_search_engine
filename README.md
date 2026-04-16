# Mini Search Engine

A small Java Spring Boot project implementing a local file search engine with:

- Inverted index
- Trie-based autocomplete
- LRU cache for query results
- TF-IDF ranking
- HTML/CSS/JavaScript frontend

## Run

From the project root:

```bash
mvn spring-boot:run
```

Open http://localhost:8080 in your browser.

## Data folder

Put text files inside the `data/` folder. The project scans `.txt`, `.md`, `.java`, and `.csv` files.
