<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="datatypes.DTUsuario" %>
<%@ page import="datatypes.DTMedico" %>
<%@ page import="java.util.List"%>

<!doctype html>

<html lang="es-UY">
<head>
<meta charset="UTF-8">

<title>Usuarios | Salud.uy</title>
<link rel="icon" type="image/png" href="<%= request.getContextPath() %>/img/logo.png">

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<!-- LINK PARA USAR BOOTSTRAP -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
<!-- TAMBIEN DE BOOTSTRAP,ES PARA EL TAMAñO -->
<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- LINKEO A CSS -->
<link rel="stylesheet"
	href="<%= request.getContextPath() %>/css/base.css">
	<jsp:include page="header.jsp"/>
</head>
<body>
<% List <DTUsuario> usuarios=(List<DTUsuario>) request.getAttribute("usuarios"); %>
<div class="container py-5 position-relative">
  <div class="row justify-content-center">
    <div class="col-lg-8">
      <div class="card glass shadow-lg">
        <div class="card-body p-4">
          <h1 class="h3 text-center mb-4">Consultar Usuarios</h1>
          <% if (usuarios != null && !usuarios.isEmpty()) { %>
           
	          <div class="table-responsive">
	            <table class="table table-hover text-center align-middle">
	              <thead>
	                <tr> 
	                  <th>Foto</th>
	                  <th>Nombre</th>
	                  <th>Tipo</th>
	                </tr>
	              </thead>
	              <tbody>
	                <% for (DTUsuario u : usuarios) { %>
	                	<tr>
	                		<td><img src="<%= request.getContextPath() %>/img/<%= u.getFoto() %>" class="avatar"></td>
	                		<td><a href="<%= request.getContextPath() %>/consultarUsuario?nick=<%= u.getNickname() %>" class="text-decoration-none"><%= u.getNickname() %></a>
	                		<% String tipo = (u instanceof DTMedico) ? "Médico" : "Paciente"; %>
	                		<td><%= tipo %></td>
	                	</tr>
	                <% } %>
	              </tbody>
	            </table>
	          </div>
	         <% } else { %>
	         	<div class="list-group-item text-secondary text-center mt-2 mb-2">No hay usuarios</div>
			<% } %>
          <div class="d-flex justify-content-center mt-4">
            <a href="<%= request.getContextPath() %>/inicio" class="btn btn-default">Volver</a>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>

	<!-- ESTO ES PARA JAVASCRIPT, DEJAR ABAJO DEL TODO EN BODY -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
		crossorigin="anonymous"></script>
	<script src="<%= request.getContextPath() %>/js/mainjs.js"></script>
</body>
</html>