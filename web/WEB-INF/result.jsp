<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:url value="/check" var="checkUrl" />
<c:url value="/style.css" var="styleUrl" />
<c:url value="/result-dates.js" var="resultDatesUrl" />
<!doctype html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Результат проверки</title>
    <link rel="stylesheet" href="${styleUrl}">
</head>
<body>
<header>
    <h1>Лабораторная работа №3</h1>
    <p><span>Огренич Екатерина</span><span>Группа Р3215</span><span>Вариант 90</span></p>
</header>
<main>
    <h2>Результат проверки</h2>
        <c:choose>
            <c:when test="${not empty error}">
                <p id="check-error" class="error" role="alert"><c:out value="${error}" /></p>
            </c:when>
            <c:otherwise>
                <div class="table-wrap">
                    <table>
                        <thead><tr><th>X</th><th>Y</th><th>R</th><th>Результат</th><th>Дата и время</th><th>Время обработки, мс</th></tr></thead>
                        <tbody id="check-results">
                            <%@ include file="result-rows.jspf" %>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    <p><a href="${checkUrl}">Вернуться к форме</a></p>
</main>
<script type="module" src="${resultDatesUrl}"></script>
</body>
</html>
