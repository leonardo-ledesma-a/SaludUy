<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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

	
		<div class="container py-5 position-relative">
		<div class="container py-5">
			<div class="row justify-content-center">
				<div class="col-lg-8">
					<div class="card glass shadow-lg">
						<div class="card-body p-4">
							<h1 class="h3 text-center mb-4">Consultar Usuario</h1>
							<form id="formReg" enctype="multipart/form-data">
								<fieldset id="camposReg">
									<div class="row g-3">
									<% List <String> usuarios=(List<String>) request.getAttribute("usuarios"); %>
									<div class= "list-group">
										<% if(usuarios!=null){ 
											for (String nickUsuario:usuarios){%>
										<!-- LLamo al servlet consultarUsuario pasando el nick -->
										<a
											href= "<%= request.getContextPath()%>/ConsultarUsuario?nick=<%= nickUsuario %> "
											class= "list-group-item list-group-item-action text-center">
											<%= nickUsuario %>
										</a>
										<% } %>	<% } %>			
									</div>
										<div class="d-flex justify-content-center gap-8 mt-5">
											<!-- -vuelvo al servlet de inicio, el se encarga -->
											<a href="<%= request.getContextPath() %>/inicio"
												class="btn btn-default px-5"> Volver </a>
										</div>
									</div>
								</fieldset>
							</form>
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