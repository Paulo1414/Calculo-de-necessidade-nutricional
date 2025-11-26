/* encapsulamento de strings */
(function(){
let altura = document.getElementById("altura");
let idade = document.getElementById("idade");
let peso = document.getElementById("peso");
let caf = document.getElementById("caf");


/* função pega os valores dos inputs para substituir a virgula por ponto */
function myFunction() {
  // Acessa o valor atual do input, substitui a vírgula por ponto e armazena na variável
  let valorCorrigido = altura.value.replace(",", ".");
  let valorCorrigidoI = idade.value.replace(",", ".");
  let valorCorrigidoP = peso.value.replace(",", ".");
  let valorCorrigidoC = caf.value.replace(",", ".");

  // Opcional: exibe o novo valor no console para depuração
  console.log("mudou para: " + valorCorrigido);

  // Atualiza o valor do elemento input com o valor corrigido
  altura.value = valorCorrigido;
  idade.value = valorCorrigidoI;
  peso.value = valorCorrigidoP;
  caf.value = valorCorrigidoC;

  // Se a intenção é usar esse valor como um número, você pode convertê-lo:
  // let numeroAltura = parseFloat(valorCorrigido);
}

/* listener no input para saber quando houve mudança no campo */
altura.addEventListener("change", myFunction);
idade.addEventListener("change", myFunction);
peso.addEventListener("change", myFunction);
caf.addEventListener("change", myFunction);

})();