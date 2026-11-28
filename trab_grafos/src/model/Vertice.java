package model;

public class Vertice<T> {
    private T valor;
    private Lista<Aresta<T>> arestas;
    private boolean visitado; 
    private int cor; 
    private int grauEntrada; 
    private float distancia;
    private Vertice<T> antecessor;

    public Vertice(T valor) {
        this.valor = valor;
        this.arestas = new Lista<>();
        this.visitado = false;
        this.cor = 0;
        this.grauEntrada = 0;
        this.distancia = 0;
        this.antecessor = null;
    }

    public T getValor() { return valor; }
    public Lista<Aresta<T>> getArestas() { return arestas; }
    public boolean isVisitado() { return visitado; }
    public void setVisitado(boolean visitado) { this.visitado = visitado; }
    public int getCor() { return cor; }
    public void setCor(int cor) { this.cor = cor; }
    
    public int getGrauEntrada() { return grauEntrada; }
    public void incrementarGrauEntrada() { this.grauEntrada++; }
    public void decrementarGrauEntrada() { this.grauEntrada--; }

    public void setGrauEntrada(int grauEntrada) { this.grauEntrada = grauEntrada; }
    
    public float getDistancia() { return distancia; }
    public void setDistancia(float distancia) { this.distancia = distancia; }
    public Vertice<T> getAntecessor() { return antecessor; }
    public void setAntecessor(Vertice<T> antecessor) { this.antecessor = antecessor; }
}
