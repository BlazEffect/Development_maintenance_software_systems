<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="com.blazeffect.persons.domain.Faculty"%>
<%@ page import="com.blazeffect.persons.domain.Department"%>
<%
Faculty f1 = new Faculty(1L, "Факультет информационных технологий", "ФИТ", "Иванов И.И.", "+7 (495) 111-11-11");
Faculty f2 = new Faculty(2L, "Экономический факультет", "ЭФ", "Петров П.П.", "+7 (495) 222-22-22");
Faculty f3 = new Faculty(3L, "Юридический факультет", "ЮФ", "Сидоров С.С.", "+7 (495) 333-33-33");
Faculty f4 = new Faculty(4L, "Факультет иностранных языков", "ФИЯ", "Кузнецова А.А.", "+7 (495) 444-44-44");
Faculty[] faculties = new Faculty[]{f1, f2, f3, f4};
pageContext.setAttribute("faculties", faculties);

Department d1 = new Department(1L, "Кафедра программирования", "КП", "Смирнов С.С.", "+7 (495) 111-22-33", 1L, f1);
Department d2 = new Department(2L, "Кафедра бухгалтерского учёта", "КБУ", "Волкова В.В.", "+7 (495) 222-33-44", 2L, f2);
Department d3 = new Department(3L, "Кафедра гражданского права", "КГП", "Морозов М.М.", "+7 (495) 333-44-55", 3L, f3);
Department d4 = new Department(4L, "Кафедра английского языка", "КАЯ", "Лебедева Л.Л.", "+7 (495) 444-55-66", 4L, f4);
Department[] departments = new Department[]{d1, d2, d3, d4};
pageContext.setAttribute("departments", departments);
%>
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
<td width="20"><a href="#" role="button"
class="btn btn-outline-primary">
<img alt="Редактировать"
src="images/icon-edit.png"></a>
</td>
<td width="20"><a href="#" role="button"
class="btn btn-outline-primary">
<img alt="Удалить"
src="images/icon-delete.png"></a>
</td>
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
id="name" name="name" />
</div>
</div>
<div class="mb-3 row">
<label for="shortName"
class="col-sm-3 col-form-label">Сокращённое название</label>
<div class="col-sm-7">
<input type="text" class="form-control"
id="shortName" name="shortName" />
</div>
</div>
<div class="mb-3 row">
<label for="head"
class="col-sm-3 col-form-label">Заведующий</label>
<div class="col-sm-7">
<input type="text" class="form-control"
id="head" name="head" />
</div>
</div>
<div class="mb-3 row">
<label for="phone"
class="col-sm-3 col-form-label">Телефон</label>
<div class="col-sm-7">
<input type="text" class="form-control"
id="phone" name="phone" />
</div>
</div>
<div class="mb-3 row">
<label for="faculty"
class="col-sm-3 col-form-label">Факультет</label>
<div class="col-sm-7">
<select name="faculty" id="faculty" class="form-control">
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