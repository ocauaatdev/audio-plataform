import Modelos.MinhasPreferidas;
import Modelos.Musica;
import Modelos.Podcast;

public class Main {
    public static void main(String[] args) {

        Musica musica = new Musica();
        musica.setTitulo("Slow Dancing in the Dark");
        musica.setCantor("Joji");
        musica.setGenero("Sad");
        musica.setDuracao(4);
        musica.setAlbum("BALLADS 1");


        for(int i = 0; i < 1500; i++){
            musica.curtir();
        }

        for(int i = 0; i < 5000; i++){
            musica.reproduzir();
        }

        musica.exibirFichaTenica();

        Podcast podcast = new Podcast();
        podcast.setTitulo("Flow Podcast");
        podcast.setApresentador("Igor 3k");
        podcast.setConvidado("Whindersson Nunes");
        podcast.setDuracao(120);

        for(int i = 0; i < 3000; i++){
            podcast.curtir();
        }
        for(int i = 0; i < 5500; i++){
            podcast.reproduzir();
        }
        podcast.exibirFichaTenica();

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(musica);
        preferidas.inclui(podcast);
    }
}
