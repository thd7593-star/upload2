<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Member List</title>
    <link rel="stylesheet" href="member.css">

    <script>
        function delBtn(nooo) {
            let ok = confirm("really?");
            if (ok) {
                location.href = 'del?num=' + nooo;
            }
        }


        function updateMemberName(nooo, naaame) {
            let name = prompt('edit?', naaame);

            if (name != null && name != "") {
                location.href = 'update?num=' + nooo + '&name=' + name;
            }


        }
    </script>
</head>
<body>

<h1>🌼 회원 리스트 🌼</h1>

<div class="member-list-wrap">
    <div class="member-row heade">
        <div class="member-name">Name</div>
        <div class="member-age">Age</div>
        <div>Action</div>
    </div>

    <c:forEach var="m" items="${members}">
        <div class="member">


            <div class="name">
               <span onclick="updateMemberName('${m.no}', '${m.name}')">
                       ${m.name}
               </span>
            </div>

            <div class="age">${m.age}</div>


            <div>
                <button onclick="delBtn(${m.no})">
                    del(${m.no})
                </button>
            </div>

        </div>
    </c:forEach>
</div>

</body>
</html>