<!doctype html>
<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>

<body>
    <h1>Thanks for joining our email list</h1>

    <p>Here is the information that you entered:</p>

    <label>Email:</label>
    <span>${requestScope.user.email}</span><br>
    <label>First Name:</label>
    <span>${requestScope.user.firstName}</span><br>
    <label>Last Name:</label>
    <span>${requestScope.user.lastName}</span><br>

    <hr>
    <p><strong>Current Date:</strong> ${requestScope.currentDate}</p>

    <h3>First two users in session list:</h3>
    <c:if test="${not empty sessionScope.users}">
        <p>User 1: ${sessionScope.users[0].firstName} ${sessionScope.users[0].lastName}</p>
        <c:if test="${sessionScope.users.size() > 1}">
            <p>User 2: ${sessionScope.users[1].firstName} ${sessionScope.users[1].lastName}</p>
        </c:if>
    </c:if>

    <p>Customer Service Email: ${initParam.custServEmail}</p>

    <p>To enter another email address, click on the Back 
        button in your browser or the Return button shown 
        below.</p>

    <form action="" method="get">
        <input type="hidden" name="action" value="join">
        <input type="submit" value="Return">
    </form>

</body>
</html>
