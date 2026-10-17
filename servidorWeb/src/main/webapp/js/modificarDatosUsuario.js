const form = document.getElementById("formPerfil");
const btnEditar = document.getElementById("btn-editar");
const btnCancelar = document.getElementById("btn-cancelar");
const btnConfirmar = document.getElementById("btn-confirmar");

btnCancelar.style.display = "none";
btnConfirmar.style.display = "none"; 

btnEditar.addEventListener("click", editFunction);
btnCancelar.addEventListener("click", cancelarFunction);
btnConfirmar.addEventListener("click", confirmarFunction);


const seccionAnt = seccion;
btnconf.style.display ="none";
btnc.style.display = "none";



function editFunction(){
		btnEditar.style.display = "none";
	btnCancelar.style.display = "block";
	btnConfirmar.style.display = "block"
	document.querySelectorAll('.campoEdit').forEach(function (c){
		c.readOnly = false;
	});
}

function cancelarFunction(){
	btnCancelar.style.display = "none";
	btnConfirmar.style.display = "none";
	btnEditar.style.display = "block";
	document.querySelectorAll('.campoEdit').forEach(function (c){
		c.readOnly = true; 
		form.reset();
	});
}

function confirmarFunction(){
	btnCancelar.style.display = "none";
	btnConfirmar.style.display = "none";
	btnEditar.style.display = "block";
	seccion.forEach(function (campoEdit) {
		campoEdit.contentEditable = "false";
	});
	c.readOnly = true;
}