package br.com.alura.musicas.modelos;

public class Audio {
    private int Duracao;
    private String titulo;
    private int curtidas;
    private int classificacao;
    private int totalReproducoes;

    public int getTotalReproducoes() {
        return totalReproducoes;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public int getDuracao() {
        return Duracao;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public void curtir(){
        this.curtidas++;
    }
    public void reproduz(){
        this.totalReproducoes++;
    }
}
