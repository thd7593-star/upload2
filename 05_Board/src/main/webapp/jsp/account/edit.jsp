<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>- edit page -</h1>

<form action="user-edit" method="post">
    <div class="info-wrap">

        <div class="info-row">
            <div>ID.</div>
            <div>${sessionScope.user.id}</div>
        </div>

        <div class="info-row">
            <div>PW.</div>
            <div>
                <input type="password" name="pw" value="${sessionScope.user.pw}">
            </div>
        </div>

        <div class="info-row">
            <div>NAME.</div>
            <div>
                <input type="text" name="name" value="${sessionScope.user.name}">
            </div>
        </div>

        <div>
            <button type="submit" class="movie-btn">done</button>
            <button type="button" class="movie-btn" onclick="history.back()">cancel</button>
        </div>

    </div>
</form>
</form>
</body>
</html>
