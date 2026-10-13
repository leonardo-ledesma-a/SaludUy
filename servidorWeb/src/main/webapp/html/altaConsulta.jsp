<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es-UY">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Alta de Consulta</title>
  <link rel="icon" type="image/png" href="../img/logo.png">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
  <link rel="stylesheet" href="../css/base.css">
</head>
<body>
  <!-- HEADER COPIADO DE BOOTSTRAP -->
  <header class="p-2 bg-dark text-white sticky-top">
    <div class="container-fluid">
      <div class="d-flex flex-wrap align-items-center justify-content-center justify-content-lg-start">
        <a href="mainMedico.html" class="d-flex align-items-center mb-3 mb-lg-0 text-white text-decoration-none">
          <img src="../img/logo.png" alt="Logo SaludUy" height="50" class="my-n5 me-3">
        </a>
        <div class="col-12 col-lg d-flex justify-content-center mb-3 mb-lg-0">
          <form class="d-flex w-100" style="max-width: 600px;" role="search">
            <input type="search" class="form-control form-control-dark me-2" placeholder="Buscar..." aria-label="Buscar">
            <button type="submit" class="btn btn-default" aria-label="Buscar">
              <i class="bi bi-search"></i>
            </button>
          </form>
        </div>
        <div class="dropdown text-end me-2">
          <a href="#" class="d-block link-light text-decoration-none dropdown-toggle" id="dropdownUser1" data-bs-toggle="dropdown" aria-expanded="false">
            <img src="../img/defaultIconMedico.png" alt="mdo" width="50" height="50" class="rounded-circle">
          </a>
          <ul class="dropdown-menu text-small" aria-labelledby="dropdownUser1">
            <li><a class="dropdown-item" href="#">Perfil</a></li>
            <li><a class="dropdown-item" href="#">Configuración</a></li>
            <li><hr class="dropdown-divider"></li>
            <li><a class="dropdown-item" href="main.html">Cerrar Sesión</a></li>
          </ul>
        </div>
      </div>
    </div>
  </header>
<%@page import="java.util.*" %>
<%@page import="datatypes.DTDiaConsulta" %>
<%@page import="datatypes.DiaSemana" %>
<% 
	List<DTDiaConsulta> lista = (List<DTDiaConsulta>) request.getAttribute("diasConsulta");
%>


  <div class="container py-5 position-relative">
    <div class="row justify-content-center">
      <div class="col-lg-8">
        <div class="card glass shadow-lg">
          <div class="card-body p-4">
            <h1 class="h3 text-center mb-4">Alta de Consulta</h1>

            <!-- MENSAJES DE ERROR (mostrar solo el que corresponda) -->
            <!--
            <div class="alert alert-danger" role="alert">
              <i class="bi bi-exclamation-triangle me-2"></i>
              El nombre de la consulta ya está en uso.
            </div>
            <div class="alert alert-danger" role="alert">
              <i class="bi bi-exclamation-triangle me-2"></i>
              No tenés la especialidad asociada al día de consulta seleccionado.
            </div>
            <div class="alert alert-danger" role="alert">
              <i class="bi bi-exclamation-triangle me-2"></i>
              La fecha seleccionada no se corresponde con el día de la semana del día de consulta.
            </div>
            -->

            <form action="altaConsulta" method="post" enctype="multipart/form-data">

              <!-- LISTADO DE DÍAS DE CONSULTA -->
            <div class="mb-4">
  <label for="diaConsulta" class="form-label">Día de consulta</label>
<select id="diaConsulta" name="nomDiaConsulta" class="form-select" required>
    <option value="">Seleccione un día de consulta</option>
    <% if (lista != null) {
        for (DTDiaConsulta dt : lista) { %>
            <option value="<%= dt.getNombre() %>">
                <%= dt.getNombre() %>
            </option>
    <%  }
    } %>
</select>
    </div>
              <div class="mb-3">
                <label for="nombre" class="form-label">Nombre de la consulta</label>
                <input type="text" id="nombre" name="nombreConsulta" class="form-control" required>
              </div>

              <div class="mb-3">
                <label for="fecha" class="form-label">Fecha</label>
                <input type="date" id="fecha" name="fecha" class="form-control" required>
              </div>

              <div class="row">
                <div class="col-md-6 mb-3">
                  <label for="numeroSala" class="form-label">Número de sala</label>
                  <input type="number" id="numeroSala" name="numSala" class="form-control" min="1" required>
                </div>
                <div class="col-md-6 mb-3">
                  <label for="cantidadNumeros" class="form-label">Cantidad de números</label>
                  <input type="number" id="cantidadNumeros" name="nroDisp" class="form-control" min="1" required>
                </div>
              </div>

              <div class="mb-3">
                <label for="imagen" class="form-label">Imagen (opcional)</label>
                <input type="file" id="imagen" name="imagen" class="form-control" accept="image/*">
              </div>

              <div class="d-flex justify-content-center gap-2 mt-4">
                <a href="mainMedico.html" class="btn btn-default">Cancelar</a>
                <button type="submit" class="btn btn-default">Dar de alta</button>
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  <script src="../js/mainjs.js"></script>
</body>
</html>