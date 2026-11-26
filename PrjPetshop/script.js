
document.getElementById("formJogo").addEventListener("submit", function(event) {
    event.preventDefault();
    const dados = new FormData();
    dados.append("name", document.getElementById("name").value);
    dados.append("tipo", document.getElementById("tipo").value);
    dados.append("raca", document.getElementById("raca").value);
    dados.append("idade", document.getElementById("idade").value);
        dados.append("sexo", document.getElementById("sexo").value);
     dados.append("nomeTutor", document.getElementById("nomeTutor").value);
    dados.append("thumbnail", document.getElementById("thumbnail").files[0]);

    fetch('http://localhost:8080/jogos/create', {
        method: "POST",
        body: dados
    })

    .then(response => {
        if (!response.ok) {
            throw new Error("Erro ao cadastrar o Animal");
        }

        return response.json();
    })

    .then(data => {
        alert("Animal cadastrado com sucesso!");
        document.getElementById("formAnimal").reset();
    })

    .catch(error => {
        alert("Erro ao cadastrar: " + error.message);
    });

});
