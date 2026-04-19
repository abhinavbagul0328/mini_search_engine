const searchInput = document.getElementById('searchInput');
const suggestionsList = document.getElementById('suggestions');
const resultsContainer = document.getElementById('results');
const clearButton = document.getElementById('clearButton');
let currentTimeout = null;

clearButton?.addEventListener('click', () => {
    searchInput.value = '';
    suggestionsList.classList.remove('visible');
    suggestionsList.innerHTML = '';
    resultsContainer.innerHTML = '<p>Type a query to start searching your files.</p>';
    searchInput.focus();
});

searchInput.addEventListener('input', () => {
    const value = searchInput.value.trim();
    if (value.length === 0) {
        suggestionsList.classList.remove('visible');
        suggestionsList.innerHTML = '';
        return;
    }

    if (currentTimeout) {
        clearTimeout(currentTimeout);
    }

    currentTimeout = setTimeout(() => {
        fetchAutocomplete(value);
        fetchResults(value);
    }, 180);
});

searchInput.addEventListener('keydown', event => {
    if (event.key === 'Enter') {
        event.preventDefault();
        fetchResults(searchInput.value.trim());
    }
});

function fetchAutocomplete(prefix) {
    fetch(`/api/autocomplete?prefix=${encodeURIComponent(prefix)}`)
        .then(response => response.json())
        .then(suggestions => {
            suggestionsList.innerHTML = suggestions
                .map(item => `<li>${item}</li>`)
                .join('');
            suggestionsList.classList.toggle('visible', suggestions.length > 0);
            suggestionsList.querySelectorAll('li').forEach(item => {
                item.addEventListener('click', () => {
                    searchInput.value = item.textContent;
                    suggestionsList.classList.remove('visible');
                    fetchResults(item.textContent);
                });
            });
        })
        .catch(console.error);
}

function fetchResults(query) {
    if (!query) {
        resultsContainer.innerHTML = '<p>No query entered yet.</p>';
        return;
    }

    fetch(`/api/search?q=${encodeURIComponent(query)}`)
        .then(response => response.json())
        .then(renderResults)
        .catch(() => {
            resultsContainer.innerHTML = '<p>Search failed. Please try again.</p>';
        });
}

function renderResults(items) {
    if (!items || items.length === 0) {
        resultsContainer.innerHTML = '<p>No results found.</p>';
        return;
    }

    resultsContainer.innerHTML = items
        .map(item => {
            const snippet = highlightTerms(item.snippet, searchInput.value.split(/\s+/));
            return `
                <article class="result-card" style="cursor: pointer;" onclick="window.location.href='/viewer.html?file=' + encodeURIComponent('${item.fileName}') + '&q=' + encodeURIComponent(document.getElementById('searchInput').value.trim())">
                    <h2>${item.fileName}</h2>
                    <div class="meta">Score: ${item.score.toFixed(2)}</div>
                    <p class="snippet">${snippet}</p>
                </article>
            `;
        })
        .join('');
}

function highlightTerms(text, terms) {
    let output = text;
    terms.forEach(term => {
        if (!term) return;
        const escaped = term.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
        output = output.replace(new RegExp(escaped, 'gi'), match => `<span class="highlight">${match}</span>`);
    });
    return output;
}

fetchResults('');
