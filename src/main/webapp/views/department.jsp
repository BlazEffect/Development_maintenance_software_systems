<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="com.blazeffect.persons.domain.Faculty"%>
<%@ page import="com.blazeffect.persons.domain.Department"%>
<!DOCTYPE html>
<html>
<meta http-equiv="Content-Type" content="text/html" charset="UTF-8">
<title>Кафедры</title>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Departments</title>
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<!-- Bootstrap CSS -->
<link rel="stylesheet" href="css/bootstrap.min.css">
<!-- jQuery -->
<script defer src="js/jquery.min.js"></script>
<!-- Bootstrap JS + Popper JS -->
<script defer src="js/bootstrap.min.js"></script>
</head>
<body>
<div class="container-fluid">
<jsp:include page="/views/header.jsp" />
<div class="container-fluid">
<div class="row justify-content-start ">
<div class="col-8 border bg-light px-4">
<h3>Список кафедр</h3>
<table class="table">
<thead>
<th scope="col">Код</th>
<th scope="col">Название</th>
<th scope="col">Сокращённое название</th>
<th scope="col">Заведующий</th>
<th scope="col">Телефон</th>
<th scope="col">Факультет</th>
<th scope="col">Редактировать</th>
<th scope="col">Удалить</th>
</thead>
<tbody>
<c:forEach var="department" items="${departments}">
<tr>
<td>${department.getId()}</td>
<td>${department.getName()}</td>
<td>${department.getShortName()}</td>
<td>${department.getHead()}</td>
<td>${department.getPhone()}</td>
<td>${department.getFaculty().getName()}</td>
<td width="20"><a href='<c:url value="/editdepartment?id=${department.getId()}" />' role="button"
class="btn btn-outline-primary">
<img alt="Редактировать"
src="images/icon-edit.png"></a></td>
<td width="20"><a href='<c:url value="/deletedepartment?id=${department.getId()}" />'
role="button" class="btn btn-outline-primary">
<img alt="Удалить" src="images/icon-delete.png"
onclick="return confirm('Удалить кафедру с кодом:'+${department.getId()}+'?')">
</a></td>
</tr>
</c:forEach>
</tbody>
</table>
</div>
<div class="col-4 border px-4">
<form method="POST" action="">
<h3>Новая кафедра</h3>
<br>
<div class="mb-3 row">
<label for="name"
class="col-sm-3 col-form-label">Название</label>
<div class="col-sm-7">
<input type="text" class="form-control"
id="inputName" name="inputName" />
</div>
</div>
<div class="mb-3 row">
<label for="shortName"
class="col-sm-3 col-form-label">Сокращённое название</label>
<div class="col-sm-7">
<input type="text" class="form-control"
id="inputShortName" name="inputShortName" />
</div>
</div>
<div class="mb-3 row">
<label for="head"
class="col-sm-3 col-form-label">Заведующий</label>
<div class="col-sm-7">
<input type="text" class="form-control"
id="inputHead" name="inputHead" />
</div>
</div>
<div class="mb-3 row">
<label for="phone"
class="col-sm-3 col-form-label">Телефон</label>
<div class="col-sm-7">
<input type="text" class="form-control"
id="inputPhone" name="inputPhone" />
</div>
</div>
<div class="mb-3 row">
<label for="faculty"
class="col-sm-3 col-form-label">Факультет</label>
<div class="col-sm-7">
<select name="inputFacultyId" id="inputFacultyId" class="form-control">
<option value="">Выберите факультет</option>
<c:forEach var="faculty" items="${faculties}">
<option value="${faculty.getId()}">
<c:out value="${faculty.getName()}"></c:out>
</option>
</c:forEach>
</select>
</div>
</div>
<p> <br>
<button type="submit"
class="btn btn-primary">Добавить</button>
</p>
</form>
</div>
</div>
</div>
</div>
</body>
</html>