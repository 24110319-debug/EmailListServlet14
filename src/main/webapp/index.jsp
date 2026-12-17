<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="<c:url value='/styles/main.css'/>" type="text/css"/>
</head>
<body>
    <h1>Join our email list</h1>
    <p>To join our email list, enter your name and email address below.</p>

    <c:if test="${not empty message}">
        <p class="error"><c:out value="${message}"/></p>
    </c:if>

    <form action="<c:url value='/emailList'/>" method="post">
        <input type="hidden" name="action" value="add">
        <input type="hidden" name="csrfToken" value="<c:out value='${sessionScope.csrfToken}'/>">

        <label for="email">Email:</label>
        <input id="email" type="email" name="email" value="<c:out value='${user.email}'/>" maxlength="254" required><br>

        <label for="firstName">First Name:</label>
        <input id="firstName" type="text" name="firstName" value="<c:out value='${user.firstName}'/>" maxlength="100" required><br>

        <label for="lastName">Last Name:</label>
        <input id="lastName" type="text" name="lastName" value="<c:out value='${user.lastName}'/>" maxlength="100" required><br>

        <label>&nbsp;</label>
        <input type="submit" value="Join Now" id="submit">
    </form>
</body>
</html>
