package model;

public class Grafo<T> {
    private Lista<Vertice<T>> vertices;

    public Grafo() {
        this.vertices = new Lista<>();
    }

    // --- (i) ADICIONAR VÉRTICE ---
    public boolean adicionarVertice(T valor) {
        if (buscarVertice(valor) != null) return false;
        vertices.adicionar(new Vertice<>(valor));
        return true;
    }

    // --- BUSCAR VÉRTICE ---
    public Vertice<T> buscarVertice(T valor) {
        Iterador<Vertice<T>> it = vertices.iterador();
        while (it.temProximo()) {
            Vertice<T> v = it.proximo();
            if (v.getValor().equals(valor)) return v;
        }
        return null;
    }

    // --- (ii) ADICIONAR ARESTA ---
    public boolean adicionarAresta(T origem, T destino, float peso) {
        Vertice<T> vo = buscarVertice(origem);
        Vertice<T> vd = buscarVertice(destino);
        if (vo == null || vd == null) return false;
        
        // Cria a aresta apontando direto para o objeto do vértice, não só para o valor
        vo.getArestas().adicionar(new Aresta<>(vo, vd, peso));
        return true;
    }

    // --- (iii) BUSCA EM LARGURA (BFS) ---
    public Lista<T> buscaEmLargura(T origemValor) {
        Vertice<T> inicio = buscarVertice(origemValor);
        Lista<T> resultado = new Lista<>();
        if (inicio == null) return resultado;

        // Zera os visitados antes de começar
        Iterador<Vertice<T>> itVert = vertices.iterador();
        while (itVert.temProximo()) itVert.proximo().setVisitado(false);

        Fila<Vertice<T>> fila = new Fila<>();
        fila.enfileirar(inicio);
        inicio.setVisitado(true);

        while (!fila.vazia()) {
            Vertice<T> atual = fila.desenfileirar();
            resultado.adicionar(atual.getValor());

            Iterador<Aresta<T>> itAresta = atual.getArestas().iterador();
            while (itAresta.temProximo()) {
                Vertice<T> vizinho = itAresta.proximo().getDestino();
                if (!vizinho.isVisitado()) {
                    vizinho.setVisitado(true);
                    fila.enfileirar(vizinho);
                }
            }
        }
        return resultado;
    }

    // --- DETECÇÃO DE CICLO (DFS com Cores) ---
    public boolean temCiclo() {
        // 0 = Branco (não visitado), 1 = Cinza (visitando), 2 = Preto (finalizado)
        Iterador<Vertice<T>> it = vertices.iterador();
        while (it.temProximo()) it.proximo().setCor(0);

        it = vertices.iterador();
        while (it.temProximo()) {
            Vertice<T> v = it.proximo();
            if (v.getCor() == 0) {
                if (dfsDetectarCiclo(v)) return true;
            }
        }
        return false;
    }

    private boolean dfsDetectarCiclo(Vertice<T> v) {
        v.setCor(1); // Marca como "visitando agora"
        Iterador<Aresta<T>> it = v.getArestas().iterador();
        while (it.temProximo()) {
            Vertice<T> vizinho = it.proximo().getDestino();
            if (vizinho.getCor() == 1) return true; // Encontrou ciclo!
            if (vizinho.getCor() == 0 && dfsDetectarCiclo(vizinho)) return true;
        }
        v.setCor(2); // Marca como "finalizado"
        return false;
    }

    // --- ORDENAÇÃO TOPOLÓGICA (Kahn) ---
    public Lista<T> ordenacaoTopologica() {
        Lista<T> ordem = new Lista<>();
        Fila<Vertice<T>> fila = new Fila<>();

        // CORREÇÃO: Zera os graus antes de começar (evita bug de rodar 2x)
        Iterador<Vertice<T>> it = vertices.iterador();
        while (it.temProximo()) {
            it.proximo().setGrauEntrada(0);
        }

        // 1. Calcula graus de entrada de todos os vértices
        it = vertices.iterador();
        while (it.temProximo()) {
            Vertice<T> v = it.proximo();
            Iterador<Aresta<T>> itA = v.getArestas().iterador();
            while (itA.temProximo()) {
                itA.proximo().getDestino().incrementarGrauEntrada();
            }
        }

        // 2. Enfileira os que têm grau de entrada 0 (sem pré-requisitos)
        it = vertices.iterador();
        while (it.temProximo()) {
            Vertice<T> v = it.proximo();
            if (v.getGrauEntrada() == 0) fila.enfileirar(v);
        }

        // 3. Processa a fila
        while (!fila.vazia()) {
            Vertice<T> v = fila.desenfileirar();
            ordem.adicionar(v.getValor());

            Iterador<Aresta<T>> itA = v.getArestas().iterador();
            while (itA.temProximo()) {
                Vertice<T> dest = itA.proximo().getDestino();
                dest.decrementarGrauEntrada();
                if (dest.getGrauEntrada() == 0) fila.enfileirar(dest);
            }
        }

        // Se a ordem não incluiu todos os vértices, é porque tem ciclo
        if (ordem.tamanho() != vertices.tamanho()) {
            return null; 
        }
        return ordem;
    }

    // --- CAMINHO CRÍTICO ---
    public Lista<T> caminhoCritico() {
        Lista<T> topo = ordenacaoTopologica();
        if (topo == null) return null; // Não é DAG (tem ciclo)

        // 1. Zera as distâncias
        Iterador<Vertice<T>> it = vertices.iterador();
        while (it.temProximo()) {
            Vertice<T> v = it.proximo();
            v.setDistancia(0.0f);
            v.setAntecessor(null);
        }

        Vertice<T> fimCaminho = null;
        float maiorDistancia = -1.0f;

        // 2. Relaxamento das arestas na ordem topológica
        Iterador<T> itTopo = topo.iterador();
        while (itTopo.temProximo()) {
            Vertice<T> v = buscarVertice(itTopo.proximo());
            
            Iterador<Aresta<T>> itA = v.getArestas().iterador();
            while (itA.temProximo()) {
                Aresta<T> a = itA.proximo();
                Vertice<T> dest = a.getDestino();
                float novaDist = v.getDistancia() + a.getPeso();
                
                if (novaDist > dest.getDistancia()) {
                    dest.setDistancia(novaDist);
                    dest.setAntecessor(v);
                }
            }

            // Guarda o vértice que tem a maior distância até agora
            if (v.getDistancia() > maiorDistancia) {
                maiorDistancia = v.getDistancia();
                fimCaminho = v;
            }
        }

        // 3. Reconstrói o caminho de trás pra frente
        Lista<T> caminho = new Lista<>();
        Vertice<T> atual = fimCaminho;
        while (atual != null) {
            caminho.adicionarInicio(atual.getValor());
            atual = atual.getAntecessor();
        }

        return caminho;
    }

    // --- MÉTODO AUXILIAR ---
    public int tamanhoVertices() {
        return vertices.tamanho();
    }
}
