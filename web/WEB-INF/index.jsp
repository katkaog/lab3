<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:url value="/check" var="checkUrl" />
<c:url value="/style.css" var="styleUrl" />
<c:url value="/points.js" var="scriptUrl" />
<!doctype html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Лабораторная работа №3</title>
    <link rel="stylesheet" href="${styleUrl}?v=rose11">
</head>
<body>
<header>
    <h1>Лабораторная работа №3</h1>
    <p><span>Огренич Екатерина</span><span>Группа Р3215</span><span>Вариант 90</span></p>
</header>
<main>
    <div class="graph-and-form">
        <div class="graph">
            <canvas id="graph" width="480" height="480" aria-label="Область попадания"></canvas>
            <p id="graph-message" class="error" role="alert"></p>
        </div>
        <form id="point-form" method="get" action="${checkUrl}" novalidate>
            <label for="x">Координата X (−3 &lt; X &lt; 3)</label>
            <input id="x" name="x" type="text" inputmode="decimal" required>

            <p id="y-label">Координата Y:</p>
            <div class="choices" role="group" aria-labelledby="y-label">
                <c:forEach var="y" begin="0" end="8">
                    <label><input type="checkbox" name="y" value="${y - 3}">${y - 3}</label>
                </c:forEach>
            </div>

            <p id="r-label">Радиус R:</p>
            <input type="hidden" id="r" name="r" value="${empty results ? '' : results[0].r}">
            <div id="r-buttons" role="group" aria-labelledby="r-label">
                <c:forEach var="radius" begin="1" end="5">
                    <button type="button" data-radius="${radius}"
                            aria-pressed="${not empty results and results[0].r eq radius}">${radius}</button>
                </c:forEach>
            </div>
            <button class="check" type="submit">Проверить</button>
            <p id="form-message" class="error" role="alert"></p>
        </form>
    </div>
    <form id="clear-history" method="post" action="${checkUrl}">
        <button type="submit" name="action" value="clear">Очистить историю</button>
    </form>
    <div class="table-wrap">
    <table aria-label="История проверок">
        <thead><tr><th>X</th><th>Y</th><th>R</th><th>Результат</th><th>Дата и время</th><th>Время обработки, мс</th></tr></thead>
        <tbody id="history-results">
            <%@ include file="result-rows.jspf" %>
        </tbody>
    </table>
    </div>
</main>
<script type="module" src="${scriptUrl}?v=rose11"></script>
</body>
</html>