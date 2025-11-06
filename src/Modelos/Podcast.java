package Modelos;

public class Podcast extends Audio implements Fichavel{
    private String apresentador;
    private String convidado;

    public String getApresentador() {
        return apresentador;
    }

    public void setApresentador(String apresentador) {
        this.apresentador = apresentador;
    }

    public String getConvidado() {
        return convidado;
    }

    public void setConvidado(String convidado) {
        this.convidado = convidado;
    }

    @Override
    public void exibirFichaTenica() {
        System.out.println("***** FICHA TÉCNICA ******" +
                "\nNome do podcast: " + this.getTitulo() + "\n Duração: " + this.getDuracao() + " minutos" +
                "\n Apresentador: " + this.getApresentador() + "\n Convidado: " + this.getConvidado() +
                "\n Classificação: " + this.getClassificacao() + "\n Total de reproduções: " + this.getTotalReproducoes() +
                "\n Total de curtidas: " + this.getCurtidas());
    }

    @Override
    public int getClassificacao() {
        if(this.getTotalReproducoes() > 10000){
            return 10;
        } else if (this.getTotalReproducoes() <= 10000 && this.getTotalReproducoes() > 5000) {
            return 5;
        }else {
            return 2;
        }
    }
}
