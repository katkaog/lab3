import { drawGraph, pointAtClick } from "./graph.js?v=rose11";
import "./result-dates.js?v=rose10";

const form = document.querySelector("#point-form");
const xInput = document.querySelector("#x");
const yInputs = form.querySelectorAll('input[name="y"]');
const radiusInput = document.querySelector("#r");
const radiusButtons = document.querySelectorAll("button[data-radius]");
const formMessage = document.querySelector("#form-message");
const graphMessage = document.querySelector("#graph-message");
const canvas = document.querySelector("#graph");
const history = document.querySelector("#history-results");
const xPattern = /^[+-]?0*(?:[0-2](?:[.,][0-9]*)?|[.,][0-9]+)$/;

function redraw() {
    drawGraph(canvas, radiusInput.value, history.rows);
}

for (const input of yInputs) {
    input.addEventListener("change", function() {
        for (const other of yInputs) {
            if (other != input) {
                other.checked = false;
            }
        }
    });
}

for (const button of radiusButtons) {
    button.addEventListener("click", function() {
        radiusInput.value = button.dataset.radius;
        formMessage.textContent = "";
        graphMessage.textContent = "";
        for (const option of radiusButtons) {
            option.setAttribute("aria-pressed", String(option == button));
        }
        redraw();
    });
}

form.addEventListener("input", function() { formMessage.textContent = ""; });
form.addEventListener("submit", function(event) {
    let error = "";
    if (!xPattern.test(xInput.value.trim())) {
        error = "Введи число X строго между −3 и 3";
    } else if (!form.querySelector('input[name="y"]:checked')) {
        error = "Выбери Y";
    } else if (!radiusInput.value) {
        error = "Выбери радиус R";
    }
    formMessage.textContent = error;
    if (error) {
        event.preventDefault();
    }
});

canvas.addEventListener("click", function (event) {
    const radius = radiusInput.value;

    if (radius == "") {
        graphMessage.textContent = "Координаты точки можно определить после выбора R";
        return;
    }
    const point = pointAtClick(canvas, event);
    const url = new URL(form.action);

    url.searchParams.set("x", point.x);
    url.searchParams.set("y", point.y);
    url.searchParams.set("r", radius);
    url.searchParams.set("source", "graph");

    window.location.assign(url.href);
});

redraw();