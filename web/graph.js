const HIT_COLOR = "green";
const MISS_COLOR = "red";
const VISIBLE_LIMIT = 6;
const PREVIEW_RADIUS = 3;

export function drawGraph(canvas, radius, rows) {
    const context = canvas.getContext("2d");
    const center = canvas.width / 2;
    const radiusValue = Number(radius);
    const pixelsPerUnit = unitSize(canvas);
    // Пока R не выбран, рисуем область для примера.
    let displayRadius = radiusValue;
    if (radiusValue === 0) {
        displayRadius = PREVIEW_RADIUS;
    }
    const radiusPixels = displayRadius * pixelsPerUnit;
    context.clearRect(0, 0, canvas.width, canvas.height);

    context.fillStyle = "#ffabd1";
    context.fillRect(center, center, radiusPixels, radiusPixels);

    context.beginPath();
    context.moveTo(center, center);
    context.lineTo(center - radiusPixels / 2, center);
    context.lineTo(center, center - radiusPixels);
    context.closePath();
    context.fill();

    context.beginPath();
    context.moveTo(center, center);
    context.arc(center, center, radiusPixels / 2, Math.PI / 2, Math.PI);
    context.closePath();
    context.fill();

    const near = 14;
    const far = canvas.width - near;
    context.strokeStyle = "black";
    context.lineWidth = 1.5;
    context.beginPath();
    context.moveTo(near, center);
    context.lineTo(far, center);
    context.moveTo(center, far);
    context.lineTo(center, near);
    context.moveTo(far - 7, center - 4);
    context.lineTo(far, center);
    context.lineTo(far - 7, center + 4);
    context.moveTo(center - 4, near + 7);
    context.lineTo(center, near);
    context.lineTo(center + 4, near + 7);

    context.fillStyle = "black";
    context.font = "14px sans-serif";
    context.fillText("x", far, center - 10);
    context.fillText("y", center + 9, near + 3);

    context.font = "12px sans-serif";
    drawMark(context, center, -radiusPixels, "-R");
    drawMark(context, center, -radiusPixels / 2, "-R/2");
    drawMark(context, center, radiusPixels / 2, "R/2");
    drawMark(context, center, radiusPixels, "R");
    context.stroke();

    for (let i = rows.length - 1; i >= 0; i--) {
        const row = rows[i];
        const savedRadius = Number(row.dataset.r);
        if (savedRadius !== radiusValue) {
            continue;
        }

        const x = center + Number(row.dataset.x) * pixelsPerUnit;
        const y = center - Number(row.dataset.y) * pixelsPerUnit;

        if (row.dataset.hit === "true") {
            context.fillStyle = HIT_COLOR;
        } else {
            context.fillStyle = MISS_COLOR;
        }

        context.beginPath();
        context.arc(x, y, 4, 0, 2 * Math.PI);
        context.fill();
    }
}

function drawMark(context, center, offset, label) {
    const x = center + offset;
    const y = center - offset;

    context.moveTo(x, center - 4);
    context.lineTo(x, center + 4);
    context.moveTo(center - 4, y);
    context.lineTo(center + 4, y);

    const labelWidth = context.measureText(label).width;
    context.fillText(label, x - labelWidth / 2, center - 10);
    context.fillText(label, center + 10, y + 5);
}

export function pointAtClick(canvas, event) {
    const rect = canvas.getBoundingClientRect();
    const center = canvas.width / 2;
    const pixelX = (event.clientX - rect.left) * canvas.width / rect.width;
    const pixelY = (event.clientY - rect.top) * canvas.height / rect.height;
    const pixelsPerUnit = unitSize(canvas);

    return {
        x: ((pixelX - center) / pixelsPerUnit).toFixed(3),
        y: ((center - pixelY) / pixelsPerUnit).toFixed(3)
    };
}

function unitSize(canvas) {
    return canvas.width / (2 * VISIBLE_LIMIT);
}