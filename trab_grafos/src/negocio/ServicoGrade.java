package negocio;

import model.Grafo;
import model.Lista;
import model.Iterador;

public class ServicoGrade {
    private Grafo<String> grafo;

    public ServicoGrade() {
        this.grafo = new Grafo<>();
    }

    public void carregarDeArquivo(String caminho) {
        this.grafo = dados.LeitorArquivo.carregarGrade(caminho);
    }

    public void adicionarDisciplina(String nome) {
        if (grafo.adicionarVertice(nome)) {
            System.out.println("Disciplina '" + nome + "' adicionada.");
        } else {
            System.out.println("Disciplina já existe.");
        }
    }

    public void adicionarPreRequisito(String origem, String destino) {
        if (grafo.adicionarAresta(origem, destino, 1.0f)) {
            System.out.println("Pré-requisito adicionado: " + origem + " -> " + destino);
        } else {
            System.out.println("Erro: Verifique se as disciplinas existem.");
        }
    }

    public void validarGrade() {
        if (grafo.temCiclo()) {
            System.out.println("❌ GRADE INVÁLIDA! Foi detectado um ciclo de pré-requisitos.");
        } else {
            System.out.println("✅ GRADE VÁLIDA! Não existem dependências circulares.");
        }
    }

    public void sugerirOrdem() {
        Lista<String> ordem = grafo.ordenacaoTopologica();
        if (ordem == null) {
            System.out.println("Não é possível sugerir uma ordem. A grade possui ciclos.");
            return;
        }
        System.out.print("Sugestão de Ordem: ");
        imprimirLista(ordem);
    }

    public void calcularCaminhoCritico() {
        Lista<String> caminho = grafo.caminhoCritico();
        if (caminho == null) {
            System.out.println("Não é possível calcular o caminho crítico. A grade possui ciclos.");
            return;
        }
        System.out.print("Caminho Crítico (Maior cadeia): ");
        imprimirLista(caminho);
        System.out.println("Mínimo de semestres (se 1 por vez): " + caminho.tamanho());
    }


        // NOVO MÉTODO: Mostrar o grafo usando BFS
    public void mostrarGrafoBfs(String origem) {
        Lista<String> bfs = grafo.buscaEmLargura(origem);
        if (bfs.tamanho() == 0) {
            System.out.println("Vértice não encontrado ou grafo vazio.");
            return;
        }
        System.out.print("BFS a partir de " + origem + ": ");
        imprimirLista(bfs);
    }
    
    // Auxiliar para formatar a saída
    private void imprimirLista(Lista<String> lista) {
        Iterador<String> it = lista.iterador();
        int count = 0;
        int total = lista.tamanho();
        while (it.temProximo()) {
            System.out.print(it.proximo());
            count++;
            if (count < total) System.out.print(" -> ");
        }
        System.out.println();
    }

}
