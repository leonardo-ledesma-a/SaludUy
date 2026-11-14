<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="servicios.DtReserva" %>
<%@ page import="servicios.DtConsulta" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="java.net.URLEncoder" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>

<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SaludUY</title>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
      crossorigin="anonymous">
<link rel="stylesheet" href="${ctx}/css/base.css">
<meta name="viewport" content="width=device-width, initial-scale=1">
</head>
<body>

<!-- HEADER PACIENTE -->
<header class="p-2 bg-dark text-white sticky-top">
  <div class="container-fluid">
    <div class="d-flex flex-wrap align-items-center">
      <a href="${ctx}/main" class="d-flex align-items-center text-white text-decoration-none">
        <img src="${ctx}/img/logo.png" alt="Logo SaludUy" height="50" class="me-3">
      </a>

      <div class="dropdown ms-auto">
        <a href="#" class="d-block link-light text-decoration-none dropdown-toggle"
           id="dropdownUser1" data-bs-toggle="dropdown" aria-expanded="false">
          <img src="${ctx}/img/defaultPaciente.jpg" alt="Perfil" width="50" height="50" class="rounded-circle">
        </a>
        <ul class="dropdown-menu dropdown-menu-end text-small" aria-labelledby="dropdownUser1">
          <li><a class="dropdown-item" href="${ctx}/cerrarSesion">Cerrar Sesión</a></li>
        </ul>
      </div>
    </div>
  </div>
</header>

<div class="container py-3">

  <!-- CONSULTA -->
  <article class="card mb-3">
    <div class="card-header d-grid align-items-center" style="grid-template-columns: 1fr auto 1fr">
      <div>
        <a href="${ctx}/main" class="btn btn-secondary p-2"><i class="bi bi-arrow-left"></i> Volver</a>
      </div>
      <h1 class="h4 mb-0 text-center"><c:out value="${consulta.nombre}" /></h1>
      <div></div>
    </div>

    <div class="card-body text-center">
      <div class="d-flex align-items-center justify-content-center mx-auto mb-3 rounded overflow-hidden bg-light"
           style="width:200px; height:200px;">
        <img src="${ctx}/img/${consulta.imagen}" alt="<c:out value='${consulta.nombre}'/>"
             style="width:100%; height:100%; object-fit:cover;"
             onerror="this.style.display='none'; this.nextElementSibling.style.display='block';">
        <i class="bi bi-clipboard2-pulse text-secondary" style="font-size:8rem; display:none;"></i>
      </div>

      <!-- CALIFICACIÓN -->
      <div class="text-warning fs-3">
        <c:forEach var="i" begin="1" end="5">
          <c:choose>
            <c:when test="${consulta.promedio >= i}"><i class="bi bi-star-fill"></i></c:when>
            <c:when test="${consulta.promedio >= i - 0.5}"><i class="bi bi-star-half"></i></c:when>
            <c:otherwise><i class="bi bi-star"></i></c:otherwise>
          </c:choose>
        </c:forEach>
      </div>
      <div class="fw-semibold">
        <fmt:formatNumber value="${consulta.promedio}" maxFractionDigits="1" /> / 5
      </div>
      <div class="text-secondary mb-3">${consulta.cantCalificaciones} calificaciones</div>

      <button type="button" class="btn btn-default">
        <i class="bi bi-star"></i> Calificar consulta
      </button>
    </div>
  </article>

  <!-- MEDICAMENTOS -->
  <section class="card">
    <h2 class="card-header text-center h4">Medicamentos</h2>
    <ul class="list-group list-group-flush">
      <c:forEach var="m" items="${medicamentos}">
        <li class="list-group-item d-flex justify-content-between align-items-center">
          <div>
            <div class="fw-semibold"><c:out value="${m.nombre}" /></div>
            <small class="text-secondary"><c:out value="${m.fecha}" /></small>
          </div>
          <button type="button" class="btn btn-default btn-sm">Retirar</button>
        </li>
      </c:forEach>
      <c:if test="${empty medicamentos}">
        <li class="list-group-item text-center text-secondary">No hay medicamentos recetados.</li>
      </c:if>
    </ul>
  </section>

</div>

<!-- SCRIPT BOOTSTRAP -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
        crossorigin="anonymous"></script>
</body>
</html>