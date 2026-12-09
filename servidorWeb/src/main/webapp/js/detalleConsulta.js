document.addEventListener("DOMContentLoaded", () => {
  const noAsistio = document.getElementById("no_asistio");
  const motivo = document.getElementById("motivo");
  const diagnostico = document.getElementById("diagnostico");
  const btnAgregarMed = document.getElementById("btnAgregarMed");
  
  function actualizar() {
	diagnostico.value = "";
	motivo.value = "";
    motivo.disabled = noAsistio.checked;
    diagnostico.disabled = noAsistio.checked;
	btnAgregarMed.disabled = noAsistio.checked;
	
	
  }

  noAsistio.addEventListener("change", actualizar);
  actualizar();
});