const cells = document.querySelectorAll(".result-date[data-timestamp]");

for (const cell of cells) {
    const date = new Date(Number(cell.dataset.timestamp));
    cell.textContent = date.toLocaleString("ru-RU");
}