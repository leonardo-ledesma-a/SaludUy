<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLEncoder" %>

<% String[] especialidades = (String[]) request.getAttribute("especialidades"); %>
<% String destino = (String) request.getAttribute("destinoEspecialidad"); %>
<% if (destino == null) { %>
	<% destino="WEB-INF/consultarConsulta"; %>
<% } %>

<div class="card mb-3">
	<h2 class="card-header text-center">Especialidades</h2>
	<div class="list-group list-group-flush">
		<% if (especialidades != null) { %>
			<% for (String esp : especialidades) { %>
				<a href="<%= request.getContextPath() %>/consultarConsulta?especialidad=<%= URLEncoder.encode(esp, "UTF-8") %>" class="list-group-item list-group-item-action"><%= esp %></a>
			<% } %>
		<% } %>
	</div>
</div>