<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <style>

        body {
            margin: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: linear-gradient(135deg, #ff0057, #6a00ff, #00eaff);
            background-size: 400% 400%;
            animation: bgMove 10s infinite alternate;
            font-family: 'Segoe UI', sans-serif;
        }

        @keyframes bgMove {
            0% {
                background-position: left;
            }
            100% {
                background-position: right;
            }
        }

        .container {
            width: 650px;
            background: #111;
            border-radius: 20px;
            box-shadow: 0 0 40px rgba(0, 0, 0, 0.7);
            padding: 20px;
        }

        .title {
            text-align: center;
            font-size: 28px;
            color: white;
            margin-bottom: 20px;
            letter-spacing: 3px;
            text-shadow: 0 0 10px #ff0057, 0 0 20px #ff0057;
        }

        .item-row {
            display: flex;
            margin: 10px 0;
            border-radius: 12px;
            overflow: hidden;
            transition: 0.3s;
        }

        .item {
            flex: 1;
            padding: 12px;
            text-align: center;
            font-weight: bold;
            color: white;
        }

        .index {
            background: #f68cb0;
        }

        .name {
            background: #c264a3;
        }

        .price {
            background: #cc487c;
        }

        .item-row:hover {
            transform: scale(1.08);
            box-shadow: 0 0 20px #fff;
            cursor: pointer;
        }

    </style>
</head>
<body>
<h1> 당신의 나이는 ${age}입니다.</h1>

<%--

1. jsp 표준 액션태그 : include

2. jstl (싸제) : jstl.jar





20살 이상 존대 / 반말
--%>

<c:if test="${age >= 20}">
    <h1>안녕하세욘~</h1>
</c:if>

<c:if test="${age < 20}">
    <h1> ㅎㅇ</h1>
</c:if>


<%--if, else if, else--%>
<c:choose>

    <c:when test="${age > 20}">
        어서오세요~
    </c:when>
    <c:when test="${age > 10}">
        어서왕~
    </c:when>
    <c:otherwise>
        안녕
    </c:otherwise>
</c:choose>
<hr>
<%--반복문 --%>
<c:forEach begin="1" end="3" step="2">
    <h1> 야르야르야르야르야르</h1>
</c:forEach>

<c:forEach begin="1" end="${age}" var="aa" step="1">
    ${aa}
</c:forEach>
<hr>
<%--step에 음수 안되고 역순도 안됨!!!!! 그렇게 하면 터짐 // 다른방법 써야함--%>
<hr>
<c:forEach items="${ar}" var="aa">
    ${aa}

</c:forEach>
<hr>
<c:forEach var="menu" items="${menus}">
    ${menu.menu} / ${menu.price}
</c:forEach>

<div style="border: 2px solid #54283f; width: 300px">
    <div style="display: flex">
        <div class="item name">번호</div>
        <div class="item name">메뉴명</div>
        <div class="item price">가격</div>
    </div>

    <c:forEach items="${menus}" var="menu" varStatus="st">
        <div class="item-row" style="display: flex">
            <div class="item index">${st.count}</div>
            <div class="item name">${menu.menu}</div>
            <div class="item price">${menu.price}</div>
        </div>
    </c:forEach>

    <%--역순으로 내리는 방법--%>
    <c:forEach var="i" begin="1" end="10" varStatus="st">
        <%--11 - i--%>
        ${st.end + 1 - i}
    </c:forEach>

    <c:forEach var="i" begin="1" end="10">

        <c:set var="v" value="${11-i}"></c:set>
        <c:out value="${v}"></c:out>
    </c:forEach>


</div>

</body>
</html>
