<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>Кафедры</title>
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
            <!-- Список кафедр -->
            <div class="col-6 border bg-light px-4">
                <h3>Список кафедр</h3>
                <table class="table">
                    <thead>
                    <tr>
                        <th scope="col">Код</th>
                        <th scope="col">Название</th>
                        <th scope="col">Сокращение</th>
                        <th scope="col">Заведующий</th>
                        <th scope="col">Телефон</th>
                        <th scope="col">Факультет</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="d" items="${departments}">
                        <tr>
                            <td>
                                <a href='<c:url value="/department"><c:param name="id" value="${d.id}"/></c:url>'>
                                    ${d.id}
                                </a>
                            </td>
                            <td>${d.name}</td>
                            <td>${d.shortName}</td>
                            <td>${d.head}</td>
                            <td>${d.phone}</td>
                            <td>
                                <c:out value="${d.faculty.name}" default="—"/>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>

            <!-- Форма редактирования -->
            <div class="col-6 border px-4">
                <form method="POST" action="">
                    <h3>Редактировать кафедру</h3>
                    <br><br>

                    <%-- id передаём скрытым полем, чтобы сервлет знал, кого обновлять --%>
                    <input type="hidden" name="inputId" value="${departmentEdit.id}" />

                    <div class="mb-3 row">
                        <label for="iddepartment" class="col-sm-3 col-form-label">
                            Код кафедры</label>
                        <div class="col-sm-6">
                            <input type="text" class="form-control" readonly
                                   value="${departmentEdit.id}" id="iddepartment" />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <br>
                        <label for="inputName" class="col-sm-3 col-form-label">
                            Название</label>
                        <div class="col-sm-6">
                            <input type="text" name="inputName" class="form-control"
                                   value="${departmentEdit.name}" id="inputName" required />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="inputShortName" class="col-sm-3 col-form-label">
                            Сокращение</label>
                        <div class="col-sm-6">
                            <input type="text" name="inputShortName" class="form-control"
                                   value="${departmentEdit.shortName}" id="inputShortName" required />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="inputHead" class="col-sm-3 col-form-label">
                            Заведующий</label>
                        <div class="col-sm-6">
                            <input type="text" name="inputHead" class="form-control"
                                   value="${departmentEdit.head}" id="inputHead" />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="inputPhone" class="col-sm-3 col-form-label">
                            Телефон</label>
                        <div class="col-sm-6">
                            <input type="text" name="inputPhone" class="form-control"
                                   value="${departmentEdit.phone}" id="inputPhone" />
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="inputFacultyId" class="col-sm-3 col-form-label">
                            Факультет</label>
                        <div class="col-sm-6">
                            <select name="inputFacultyId" class="form-select" id="inputFacultyId" required>
                                <option value="">-- выберите факультет --</option>
                                <c:forEach var="f" items="${faculties}">
                                    <option value="${f.id}"
                                        <c:if test="${f.id == departmentEdit.idFaculty}">selected</c:if>>
                                        ${f.name}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>

                    <p>
                        <br><br><br>
                        <button type="submit" class="btn btn-primary">Редактировать</button>
                        <a href='<c:url value="/department" />' role="button"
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