
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="servicios.DtConsultaArchivada" %>
<%@ page import="servicios.DtReservaArchivada" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="java.net.URLEncoder" %>

<%!
private String escaparHtml(String texto) {
    if (texto == null) return "";
    return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
}
%>

<%	DtConsultaArchivada consulta = (DtConsultaArchivada) request.getAttribute("consultaArchivada");
	List<DtReservaArchivada> reservas = (List<DtReservaArchivada>) request.getAttribute("reservasArchivadas");
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="es-UY">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Consulta archivada | SaludUy</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet" href="<%= ctx %>/css/base.css">
</head>

<body>

    <jsp:include page="header.jsp" />

    <div class="container py-5">
		
		<div class="mt-4">
      		<a href="<%= ctx %>/perfil?nick=<%= URLEncoder.encode(consulta.getNicknameMedico(), "UTF-8") %>" class="btn btn-secondary mb-4">
        		<i class="bi bi-arrow-left"></i>Volver 
      		</a>
    	</div>

        <!-- DATOS DE LA CONSULTA ARCHIVADA -->
        <div class="card mb-4">

            <h2 class="card-header text-center">
                Consulta archivada
            </h2>

            <div class="card-body">

                <h4 class="mb-4">
                    <%= escaparHtml(consulta.getNombre()) %>
                </h4>

                <p><strong>Médico:</strong>
                    <%= escaparHtml(consulta.getNicknameMedico()) %>
                </p>

                <p><strong>Fecha de consulta:</strong>
                    <%= LocalDate.parse(consulta.getFechaConsulta()).format(formato) %>
                </p>

                <p><strong>Fecha de archivo:</strong>
                    <%= LocalDate.parse(consulta.getFechaArchivo()).format(formato) %>
                </p>

                <p><strong>Día de consulta:</strong>
                    <%= escaparHtml(consulta.getNombreDiaConsulta()) %>
                </p>

                <p><strong>Número de sala:</strong>
                    <%= consulta.getNumeroSala() %>
                </p>

                <p><strong>Cantidad de números:</strong>
                    <%= consulta.getCantidadNumeros() %>
                </p>

                <p><strong>Costo:</strong>
                    $<%= String.format("%.2f", consulta.getCosto()) %>
                </p>

            </div>
        </div>

        <!-- RESERVAS HISTÓRICAS -->
        <div class="card">

            <h2 class="card-header text-center">
                Reservas archivadas
            </h2>

            <% if (reservas != null && !reservas.isEmpty()) { %>

                <div class="table-responsive">
                    <table class="table table-striped table-hover align-middle mb-0">

                        <thead class="table-light">
                            <tr>
                                <th>Paciente</th>
                                <th>Número</th>
                                <th>Fecha reserva</th>
                                <th>Costo</th>
                                <th>Beneficio</th>
                                <th>Asistió</th>
                                <th>Motivo</th>
                                <th>Diagnóstico</th>
                            </tr>
                        </thead>

                        <tbody>

                        <% for (DtReservaArchivada r : reservas) { %>

                            <tr>
                                <td><%= escaparHtml(r.getNicknamePaciente()) %></td>
                                <td><%= r.getNumero() %></td>
                                <td><%= LocalDate.parse(r.getFechaReserva()).format(formato) %></td>
                                <td>$<%= String.format("%.2f", r.getCosto()) %></td>
                                <td><%= r.isUsaBeneficio() ? "Sí" : "No" %></td>
                                <td><%= r.isAsiste() ? "Sí" : "No" %></td>

                                <td>
                                    <%= (r.getMotivo() == null || r.getMotivo().isBlank())
                                        ? "Sin registrar"
                                        : escaparHtml(r.getMotivo()) %>
                                </td>

                                <td>
                                    <%= (r.getDiagnostico() == null || r.getDiagnostico().isBlank())
                                        ? "Sin registrar"
                                        : escaparHtml(r.getDiagnostico()) %>
                                </td>
                            </tr>

                        <% } %>

                        </tbody>
                    </table>
                </div>

            <% } else { %>

                <div class="text-center text-secondary p-4">
                    Esta consulta no tiene reservas archivadas.
                </div>

            <% } %>

        </div>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
