package dados;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import model.Grafo;

public class LeitorArquivo {
    
    public static Grafo<String> carregarGrade(String caminhoArquivo) {
        Grafo<String> grafo = new Grafo<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;
                
                String[] partes = linha.split(";");
                String tipo = partes[0];
                
                if (tipo.equals("DISC")) {
                    grafo.adicionarVertice(partes[1]);
                } else if (tipo.equals("REQ")) {
                    float peso = 1.0f; 
                    grafo.adicionarAresta(partes[1], partes[2], peso);
                }
            }
            // Mostra quantos vértices foram lidos!
            System.out.println("Grade carregada com sucesso! (" + grafo.tamanhoVertices() + " disciplinas lidas)");
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        
        return grafo;
    }
}
