package br.com.alura.musicas.Teste;

import br.com.alura.musicas.modelos.Musica;
import br.com.alura.musicas.modelos.Podcast;
import br.com.alura.musicas.modelos.Preferidas;

public class Teste {
    public static void main(String[] args) {
        Musica musica = new Musica();
        musica.setCantor("Crytopsy");
        musica.setTitulo("Split Your Guts");
        musica.setGenero("Brutal Death Metal");
        musica.setAlbum("None So Vile");

        for (int i = 0; i < 10; i++) musica.reproduz();
        for (int i = 0; i < 50; i++) musica.curtir();

        Podcast podcast = new Podcast();
        podcast.setHost("Igor3K");
        podcast.setEpisodio("Ep-34: Igor Fina + Renato Cariani");
        podcast.setDescricao("Convidados Especiais");
        podcast.setTitulo("Igor Fina e Renato Cariani");

        for (int i = 0; i < 10; i++) podcast.reproduz();
        for (int i = 0; i < 50; i++) podcast.curtir();

        Preferidas preferidas = new Preferidas();
        preferidas.inclui(musica);
        preferidas.inclui(podcast);
    }
}
