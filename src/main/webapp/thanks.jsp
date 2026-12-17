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
    <h1>Thanks for joining our email list</h1>
    <p>Here is the information that you entered:</p>

    <p><label>Email:</label> <span><c:out value="${user.email}"/></span></p>
    <p><label>First Name:</label> <span><c:out value="${user.firstName}"/></span></p>
    <p><label>Last Name:</label> <span><c:out value="${user.lastName}"/></span></p>

    <p>To enter another email address, click on the Return button shown below.</p>

    <form action="<c:url value='/emailList'/>" method="get">
        <input type="submit" value="Return">
    </form>
</body>
</html>
