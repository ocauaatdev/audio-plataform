package Modelos;

public class Musica extends Audio implements Fichavel{
    private String cantor;
    private String genero;
    private String album;

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getCantor() {
        return cantor;
    }

    public void setCantor(String cantor) {
        this.cantor = cantor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public void exibirFichaTenica() {
        System.out.println("***** FICHA TÉCNICA ******" +
                "\nNome da música: " + this.getTitulo() + "\n Duração: " + this.getDuracao() + " minutos" +
                "\n Cantor: " + this.getCantor() + "\n Gênero: " + this.getGenero() +
                "\n Classificação: " + this.getClassificacao() + "\n Total de reproduções: " + this.getTotalReproducoes() +
                "\n Total de curtidas: " + this.getCurtidas() + "\n Álbum: " + this.getAlbum());
    }

    @Override
    public int getClassificacao() {
        if(this.getCurtidas() > 1000){
            return 10;
        } else if (this.getCurtidas() <= 1000 && this.getCurtidas() > 500) {
            return 5;
        }else {
            return 2;
        }
    }
}
