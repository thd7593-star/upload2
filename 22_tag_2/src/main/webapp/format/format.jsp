<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>
    <title>Title</title>
 <style>   /* 리스트 영역 */
 body {
     margin: 0;
     font-family: Arial, sans-serif;
     background: linear-gradient(135deg, #ff9a9e, #fad0c4);
 }

 /* 중앙 정렬 전용 wrapper */
 .wrapper {
     display: flex;
     justify-content: center;
     padding-top: 80px;
 }

 /* 카드 */
 .container {
     background: white;
     width: 600px;
     padding: 30px;
     border-radius: 20px;
     box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
 }

 /* 제목 */
 h1 {
     text-align: center;
     color: #ff4f81;
     margin-bottom: 20px;
 }

 /* 리스트 */
 .row {
     display: flex;
     justify-content: space-between;
     align-items: center;
     padding: 12px;
     margin: 8px 0;
     background: #ffe6f0;
     border-radius: 10px;
     transition: 0.3s;
 }

 .row:hover {
     background: #ffb6d9;
     transform: scale(1.02);
 }

 /* 칸 */
 .item {
     flex: 1;
     text-align: center;
 }

 .item.no {
     font-weight: bold;
 }

 .item.price {
     color: #ff4f81;
     font-weight: bold;
 }

 .item.date {
     font-size: 13px;
     color: gray;
 }
 </style>
</head>
<body>

<h1> format jsp 영역</h1>

${a}
<hr>
<fmt:formatNumber value="${a}"></fmt:formatNumber>
<hr>
<fmt:formatNumber value="${a}" type="currency" currencySymbol="$"></fmt:formatNumber>
<hr>
<fmt:formatNumber value="${b}"/>
<hr>
<fmt:formatNumber value="${b}" type="percent"/>
<hr>
<fmt:formatNumber value="${b}" pattern="0.00000"/>
<hr>
<fmt:formatNumber value="${b}" pattern="#.#####"/>
<hr>
<fmt:formatNumber value="${b}" pattern="0,00.000"/>
<hr>
<fmt:formatNumber value="${b}" pattern="#,##.###"/>
<hr>
<fmt:formatNumber value="${c}" pattern="#,##.00"/>
<hr>
${d}
<hr>
<fmt:formatDate value="${d}"/>
<hr>
<fmt:formatDate value="${d}" type="date" dateStyle="short"/>
<hr>
<fmt:formatDate value="${d}" type="date" dateStyle="long"/>
<hr>
<fmt:formatDate value="${d}" type="time" timeStyle="short"/>
<hr>
<fmt:formatDate value="${d}" type="time" timeStyle="long"/>
<hr>
<%--믹스가능--%>
<fmt:formatDate value="${d}" type="both" dateStyle="short" timeStyle="long"/>
<hr>
<fmt:formatDate value="${d}" pattern="yyyy-MM-dd / hh:mm"/>
<hr>
<%-- 과자내용들 출력 --%>

<div class="container">

    <c:forEach items="${snacks}" var="s">

        <div class="r

            <div class="no">${s.no}</div>
            <div class="name">${s.name}</div>

            <div class="price">
                ₩<fmt:formatNumber value="${s.price}" pattern="#,###.00"/>
            </div>

            <div class="date">
                <fmt:formatDate value="${s.date}" type="date" pattern="yyyy-MM-dd"/>
            </div>
        </div>

    </c:forEach>

</div>

</body>
</html>
