const urlParams = new URLSearchParams(window.location.search);
const fileName = urlParams.get('file');
const query = urlParams.get('q');

document.getElementById('filenameDisplay').textContent = fileName;

const viewerContent = document.getElementById('viewerContent');
const contentWrapper = document.getElementById('contentWrapper');
const matchCount = document.getElementById('matchCount');

function highlightAndCount() {
    if (!query) {
        matchCount.style.display = 'none';
        return;
    }
    const instance = new Mark(viewerContent);
    instance.mark(query, {
        done: function(totalMarks) {
            matchCount.textContent = totalMarks + ' match' + (totalMarks !== 1 ? 'es' : '');
            // Scroll to first match
            const firstMark = document.querySelector('mark');
            if (firstMark) {
                firstMark.scrollIntoView({ behavior: 'smooth', block: 'center' });
            }
        }
    });
}

function loadContent() {
    if (!fileName) {
        viewerContent.innerHTML = '<p>Error: No file specified.</p>';
        return;
    }

    const ext = fileName.split('.').pop().toLowerCase();

    // Handling Native Browsers for PDF
    if (ext === 'pdf') {
        const pdfUrl = `/api/file/raw?name=${encodeURIComponent(fileName)}#search=${encodeURIComponent(query)}`;
        contentWrapper.innerHTML = `<iframe class="pdf-frame" src="${pdfUrl}"></iframe>`;
        matchCount.textContent = 'Native highlighting active';
        matchCount.style.background = 'rgba(111, 128, 255, 0.2)';
        matchCount.style.color = '#c5d0ff';
        matchCount.style.border = '1px solid rgba(111, 128, 255, 0.3)';
        return;
    }

    // Process other files
    if (ext === 'md') {
        fetch(`/api/file?name=${encodeURIComponent(fileName)}`)
            .then(res => res.text())
            .then(text => {
                viewerContent.innerHTML = marked.parse(text);
                highlightAndCount();
            });
    } else if (['java', 'js', 'py', 'cpp', 'c', 'html', 'css', 'json', 'xml'].includes(ext)) {
        fetch(`/api/file?name=${encodeURIComponent(fileName)}`)
            .then(res => res.text())
            .then(text => {
                const codeNode = document.createElement('code');
                codeNode.className = `language-${ext}`;
                codeNode.textContent = text;
                const preNode = document.createElement('pre');
                preNode.appendChild(codeNode);
                viewerContent.innerHTML = '';
                viewerContent.appendChild(preNode);
                hljs.highlightElement(codeNode);
                highlightAndCount();
            });
    } else if (ext === 'txt') {
        fetch(`/api/file?name=${encodeURIComponent(fileName)}`)
            .then(res => res.text())
            .then(text => {
                const preNode = document.createElement('pre');
                preNode.style.whiteSpace = 'pre-wrap';
                preNode.textContent = text;
                viewerContent.innerHTML = '';
                viewerContent.appendChild(preNode);
                highlightAndCount();
            });
    } else {
        // Use backend Tika HTML Conversion (Excel, PPT, Word, Docx, etc.)
        fetch(`/api/file/html?name=${encodeURIComponent(fileName)}`)
            .then(res => res.text())
            .then(html => {
                viewerContent.innerHTML = html;
                highlightAndCount();
            })
            .catch(() => {
                viewerContent.innerHTML = '<p>Cannot preview this format accurately.</p>';
            });
    }
}

loadContent();
