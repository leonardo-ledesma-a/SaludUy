<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page session="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
</head>
<body>

		<%  HttpSession sesion = request.getSession(false);
    		String foto = (sesion != null) ? (String) sesion.getAttribute("foto") : null; %>

		<header class="p-2 bg-dark text-white sticky-top">
  			<div class="container-fluid">

   				<form class="mb-2" role="search">
      				<input type="search" class="form-control form-control-dark" placeholder="No implementada..." aria-label="Buscar">
    			</form>

    			<div class="d-flex align-items-center justify-content-between">
      				<a href="<%= request.getContextPath() %>/inicio" class="d-flex align-items-center text-white text-decoration-none">
        				<img src="<%= request.getContextPath() %>/img/logo.png" alt="Logo SaludUy" height="50">
      				</a>

      				<div class="dropdown">
        				<a href="#" class="d-block link-light text-decoration-none dropdown-toggle" id="dropdownUser1" data-bs-toggle="dropdown" aria-expanded="false">
          					<img src="<%= request.getContextPath() %>/imagen?nombre=<%= foto %>" alt="Perfil" width="50" height="50" class="rounded-circle">
        				</a>
        				<ul class="dropdown-menu dropdown-menu-end text-small" aria-labelledby="dropdownUser1">
          					<li><a class="dropdown-item" href="<%= request.getContextPath() %>/cerrarSesion">Cerrar Sesión</a></li>
        				</ul>
      				</div>
    			</div>
  			</div>
		</header>

</body>
</html>