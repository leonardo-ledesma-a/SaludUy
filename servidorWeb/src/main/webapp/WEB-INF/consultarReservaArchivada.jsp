
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="servicios.DtConsultaArchivada" %>
<%@ page import="servicios.DtReservaArchivada" %>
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

<% 	DtConsultaArchivada consulta = (DtConsultaArchivada) request.getAttribute("consultaArchivada");
	DtReservaArchivada reserva = (DtReservaArchivada) request.getAttribute("reservaArchivada");
	DateTimeFormatter formato =    DateTimeFormatter.ofPattern("dd/MM/yyyy");
	String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="es-UY">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Mi reserva archivada | SaludUy</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet" href="<%= ctx %>/css/base.css">
</head>

<body>

<jsp:include page="header.jsp" />

<div class="container py-5">

    <a href="<%= ctx %>/perfil?nick=<%= URLEncoder.encode(reserva.getNicknamePaciente(), "UTF-8") %>"class="btn btn-secondary mb-4">
    	<i class="bi bi-arrow-left"></i>Volver 
    </a>

    <!-- CONSULTA ARCHIVADA -->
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

        </div>
    </div>

    <!-- RESERVA DEL PACIENTE -->
    <div class="card">

        <h2 class="card-header text-center">
            Mi reserva archivada
        </h2>

        <div class="card-body">

            <p><strong>Paciente:</strong>
                <%= escaparHtml(reserva.getNicknamePaciente()) %>
            </p>

            <p><strong>Número de paciente:</strong>
                <%= reserva.getNumero() %>
            </p>

            <p><strong>Fecha de reserva:</strong>
                <%= LocalDate.parse(reserva.getFechaReserva()).format(formato) %>
            </p>

            <p><strong>Costo:</strong>
                $<%= String.format("%.2f", reserva.getCosto()) %>
            </p>

            <p><strong>Usó beneficio:</strong>
                <%= reserva.isUsaBeneficio() ? "Sí" : "No" %>
            </p>

            <p><strong>Asistencia:</strong>
                <%= reserva.isAsiste()
                    ? "Asistió"
                    : "No consta asistencia" %>
            </p>

            <hr>

            <p><strong>Motivo:</strong>
                <%= reserva.getMotivo() == null
                    || reserva.getMotivo().isBlank()
                    ? "Sin registrar"
                    : escaparHtml(reserva.getMotivo()) %>
            </p>

            <p><strong>Diagnóstico:</strong>
                <%= reserva.getDiagnostico() == null
                    || reserva.getDiagnostico().isBlank()
                    ? "Sin registrar"
                    : escaparHtml(reserva.getDiagnostico()) %>
            </p>

        </div>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
