<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    String mensaje = (String) session.getAttribute("mensaje");
    if (mensaje != null) {
        session.removeAttribute("mensaje");   // se muestra una sola vez
%>
    <div class="toast-container position-fixed bottom-0 end-0 p-3">
        <div id="toastMensaje" class="toast btn-default sin-hover" role="alert" aria-live="assertive" aria-atomic="true">
            <div class="toast-header btn-default sin-hover">
                <img src="<%= request.getContextPath() %>/img/logo.png" class="rounded me-2" alt="logo" height="20">
                <strong class="me-auto">SaludUY</strong>
                <button type="button" class="btn-close" data-bs-dismiss="toast" aria-label="Cerrar"></button>
            </div>
            <div class="toast-body"><%= mensaje %></div>
        </div>
    </div>
    <script>
        window.addEventListener("load", function () {
            new bootstrap.Toast(document.getElementById("toastMensaje"), { delay: 4000 }).show();
        });
    </script>
<% } %>