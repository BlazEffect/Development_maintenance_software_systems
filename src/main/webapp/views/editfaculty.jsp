<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>Факультеты</title>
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
        <div class="row justify-content-start">
            <!-- Список факультетов -->
            <div class="col-6 border bg-light px-4">
                <h3>Список факультетов</h3>
                <table class="table">
                    <thead>
                    <tr>
                        <th scope="col">Код</th>
                        <th scope="col">Название</th>
                        <th scope="col">Сокращение</th>
                        <th scope="col">Декан</th>
                        <th scope="col">Телефон</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="faculty" items="${faculties}">
                        <tr>
                            <td>${faculty.id}</td>
                            <td>${faculty.name}</td>
                            <td>${faculty.shortName}</td>
                            <td>${faculty.dean}</td>
                            <td>${faculty.phone}</td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>

            <!-- Форма редактирования -->
            <div class="col-6 border px-4">
                <form method="POST" action="">
                    <h3>Редактировать факультет</h3>
                    <br><br>

                    <%-- id передаём скрытым полем, чтобы сервлет знал, кого обновлять --%>
                    <input type="hidden" name="inputId" value="${facultyEdit.id}" />

                    <div class="mb-3 row">
                        <label for="idfaculty" class="col-sm-3 col-form-label">
                            Код факультета</label>
                        <div class="col-sm-6">
                            <input type="text" class="form-control" readonly
                                   value="${facultyEdit.id}" id="idfaculty" />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <br>
                        <label for="inputName" class="col-sm-3 col-form-label">
                            Название</label>
                        <div class="col-sm-6">
                            <input type="text" name="inputName" class="form-control"
                                   value="${facultyEdit.name}" id="inputName" required />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="inputShortName" class="col-sm-3 col-form-label">
                            Сокращение</label>
                        <div class="col-sm-6">
                            <input type="text" name="inputShortName" class="form-control"
                                   value="${facultyEdit.shortName}" id="inputShortName" required />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="inputDean" class="col-sm-3 col-form-label">
                            Декан</label>
                        <div class="col-sm-6">
                            <input type="text" name="inputDean" class="form-control"
                                   value="${facultyEdit.dean}" id="inputDean" />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="inputPhone" class="col-sm-3 col-form-label">
                            Телефон</label>
                        <div class="col-sm-6">
                            <input type="text" name="inputPhone" class="form-control"
                                   value="${facultyEdit.phone}" id="inputPhone" />
                        </div>
                    </div>

                    <p>
                        <br><br><br>
                        <button type="submit" class="btn btn-primary">Редактировать</button>
                        <a href='<c:url value="/faculty" />' role="button"
                           class="btn btn-secondary">Отменить</a>
                        <br>
                    </p>
                </form>
            </div>
        </div>
    </div>
</div>
</body>
</html>