package Modelos;

public class MinhasPreferidas {
    
    public void inclui(Audio audio){
        if (audio.getClassificacao() >= 9) {
            System.out.println(audio.getTitulo() + " É um sucesso absoluto");
        } else if (audio.getClassificacao() <= 5 && audio.getClassificacao() > 2) {
            System.out.println(audio.getTitulo() + " É uma boa opção de consumo");
        }
        else {
            System.out.println(audio.getTitulo() + " Bom para ouvir depois");
        }
    }
}
