<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="com.blazeffect.persons.domain.Faculty"%>
<%
Faculty f1 = new Faculty(1L, "Факультет информационных технологий", "ФИТ", "Иванов И.И.", "+7 (495) 111-11-11");
Faculty f2 = new Faculty(2L, "Экономический факультет", "ЭФ", "Петров П.П.", "+7 (495) 222-22-22");
Faculty f3 = new Faculty(3L, "Юридический факультет", "ЮФ", "Сидоров С.С.", "+7 (495) 333-33-33");
Faculty f4 = new Faculty(4L, "Факультет иностранных языков", "ФИЯ", "Кузнецова А.А.", "+7 (495) 444-44-44");
Faculty[] faculties = new Faculty[]{f1, f2, f3, f4};
int length = faculties.length;
pageContext.setAttribute("faculties", faculties);
%>
<!DOCTYPE html>
<html>
<meta http-equiv="Content-Type" content="text/html" charset="UTF-8">
<title>Факультеты</title>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Faculties</title>
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<!-- Bootstrap CSS -->
<link rel="stylesheet" href="css/bootstrap.min.css">
<!-- jQuery -->
<script defer src="js/jquery-3.6.4.js"></script>
<!-- Bootstrap JS + Popper JS -->
<script defer src="js/bootstrap.min.js"></script>
</head>
<body>
<div class="container-fluid">
<jsp:include page="/views/header.jsp" />
<div class="container-fluid">
<div class="row justify-content-start ">
<div class="col-8 border bg-light px-4">
<h3>Список факультетов</h3>
<table class="table">
<thead>
<th scope="col">Код</th>
<th scope="col">Название</th>
<th scope="col">Сокращённое название</th>
<th scope="col">Декан</th>
<th scope="col">Телефон</th>
<th scope="col"> Редактировать</th>
<th scope="col">Удалить</th>
</thead>
<tbody>
<c:forEach var="faculty" items="${faculties}">
<tr>
<td>${faculty.getId()}</td>
<td>${faculty.getName()}</td>
<td>${faculty.getShortName()}</td>
<td>${faculty.getDean()}</td>
<td>${faculty.getPhone()}</td>
<td width="20"><a href="#" role="button"
class="btn btn-outline-primary">
<img alt="Редактировать"
src="images/icon-edit.png"></a></td>
<td width="20"><a href="#" role="button"
class="btn btn-outline-primary">
<img alt="Удалить"
src="images/icon-delete.png"></a></td>
</tr>
</c:forEach>
</tbody>
</table>
</div>
<div class="col-4 border px-4">
<form method="POST" action="">
<h3>Новый факультет</h3>
<div class="mb-3">
<br> <label for="inputName"
class="col-sm-3 col-form-label">Название</label>
<div class="col-sm-6">
<input type="text" name="inputName"
class="form-control" id="inputName" />
</div>
</div>
<div class="mb-3">
<label for="inputShortName"
class="col-sm-3 col-form-label">Сокращённое название</label>
<div class="col-sm-6">
<input type="text" name="inputShortName"
class="form-control" id="inputShortName" />
</div>
</div>
<div class="mb-3">
<label for="inputDean"
class="col-sm-3 col-form-label">Декан</label>
<div class="col-sm-6">
<input type="text" name="inputDean"
class="form-control" id="inputDean" />
</div>
</div>
<div class="mb-3">
<label for="inputPhone"
class="col-sm-3 col-form-label">Телефон</label>
<div class="col-sm-6">
<input type="text" name="inputPhone"
class="form-control" id="inputPhone" />
</div>
</div>
<p>
<br> <br>
<button type="submit"
class="btn btn-primary">Добавить</button>
<br>
</p>
</form>
</div>
</div>
</div>
</div>
</body>
</html>