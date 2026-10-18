const form = document.getElementById("formPerfil");
const btnEditar = document.getElementById("btn-editar");
const btnCancelar = document.getElementById("btn-cancelar");
const btnConfirmar = document.getElementById("btn-confirmar");
const campos = document.querySelectorAll('.campoEdit');
btnCancelar.style.display = "none";
btnConfirmar.style.display = "none";

mostrarBotonesBorrar(false);


function mostrarBotonesBorrar(visible) {
	document.querySelectorAll(".btn-delete").forEach(function(b){
	b.style.display = visible ? "" : "none";
	});
}


btnEditar.addEventListener("click", editFunction);
btnCancelar.addEventListener("click", cancelarFunction);

function editFunction() {
  btnEditar.style.display = "none";
  btnCancelar.style.display = "block";
  btnConfirmar.style.display = "block";
  mostrarBotonesBorrar(true);
  campos.forEach(function (c) {
    c.readOnly = false;
    c.classList.add("editando");
  });
}

function bloquearCampos() {
  campos.forEach(function (c) {
    c.readOnly = true;
    c.classList.remove("editando");
	
  });
  mostrarBotonesBorrar(false);
  btnCancelar.style.display = "none";
  btnConfirmar.style.display = "none";
  btnEditar.style.display = "block";
}

function cancelarFunction() {
  form.reset();
  bloquearCampos();
}