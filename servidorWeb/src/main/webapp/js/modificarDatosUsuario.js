const btn = document.getElementById("btn-editar");
btn.addEventListener("click", editFunction);

const btnc = document.getElementById("btn-cancelar");
btnc.addEventListener("click", cancelarFunction);

const btnconf = document.getElementById("btn-confirmar");
btnconf.addEventListener("click", confirmarFunction);

const seccion = document.querySelectorAll("#carta-1 .campoEdit, #carta-2 .campoEdit");
const seccionAnt = seccion;
btnconf.style.display ="none";
btnc.style.display = "none";

function editFunction(){
	

	seccion.forEach(function (campoEdit) {
		campoEdit.contentEditable = "true";
	});
	btn.style.display = "none";
	btnc.style.display = "block";
	btnconf.style.display = "block";
}

function cancelarFunction(){
	seccion.forEach(function (campoEdit) {
		campoEdit.contentEditable = "false";
	});
		btn.style.display = "block";
		btnc.style.display = "none";	
		btnconf.style.display = "none";
}

function confirmarFunction(){
	seccion.forEach(function (campoEdit) {
		campoEdit.contentEditable = "false";
	});
	btnconf.style.display = "none";
	btn.style.display = "block";
	btnc.style.display = "none";
}