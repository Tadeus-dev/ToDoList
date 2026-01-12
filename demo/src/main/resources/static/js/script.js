const API_URL = '/task';

const form = document.getElementById('tarefaForm');
const input = document.getElementById('tarefaInput');

// Ouvindo o evento de "submit" (envio) do formulário
form.addEventListener('submit', async (event) => {
    // 1. Evita que a página recarregue (comportamento padrão do HTML)
    event.preventDefault();

    // 2. Chama a função que já criamos para salvar na API
    await adicionarTarefa();
});

//Função para listar todas a tarefas! (GET)
async function listarTarefas() {
    try {
        const res = await fetch(API_URL);
        const tarefas = await res.json();
        const ul = document.getElementById('listaTarefas');
        ul.innerHTML = '';
        
        tarefas.forEach(t => {
            ul.innerHTML += `
                <li>
                    <span>${t.titulo}</span>
                    <button class="btn-delete" onclick="deletarTarefa(${t.id})">Excluir</button>
                </li>`;
        });
    } catch (error) {
        console.error("Erro ao buscar tarefas:", error);
    }
}

//Função para adicionar uma nova tarefa (POST)
async function adicionarTarefa() {
    //Remove os espaços em branco no início e no fim do título;
    const titulo = input.value.trim();
    //O título não pode estar vazio, a função para aqui.
    if (!titulo) return;

    //Obtém a tarefa (input) do usuário
    //const input = document.getElementById('tarefaInput');
    //Verifica se o input (tarefa) está vazia.
    //if (!input.value) return alert("Digite um título!");

    await fetch(API_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ titulo: input.value })
    });
    
    input.value = ''; //Limpa atarefa digitada
    listarTarefas(); //Mostra todas as tarefas
}

//Função para deletar uma tarefa pelo id; (DELETE)
async function deletarTarefa(id) {
    if (confirm("Deseja realmente excluir?")) {
        await fetch(`${API_URL}/${id}`, { method: 'DELETE' });
        listarTarefas();
    }
}

// Inicia a lista ao carregar
listarTarefas();