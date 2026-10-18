const form = document.getElementById("formPerfil");
const btnEditar = document.getElementById("btn-editar");
const btnCancelar = document.getElementById("btn-cancelar");
const btnConfirmar = document.getElementById("btn-confirmar");
const campos = document.querySelectorAll('.campoEdit');
btnCancelar.style.display = "none";
btnConfirmar.style.display = "none";

btnEditar.addEventListener("click", editFunction);
btnCancelar.addEventListener("click", cancelarFunction);

function editFunction() {
  btnEditar.style.display = "none";
  btnCancelar.style.display = "block";
  btnConfirmar.style.display = "block";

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

  btnCancelar.style.display = "none";
  btnConfirmar.style.display = "none";
  btnEditar.style.display = "block";
}

function cancelarFunction() {
  form.reset();
  bloquearCampos();
}