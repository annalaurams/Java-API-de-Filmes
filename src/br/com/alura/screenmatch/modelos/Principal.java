package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.modelos.Filme;
import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {
        Filme favorito = new Filme();

        favorito.setNome("The Matrix");
        favorito.setAnoDeLancamento(1999);
        favorito.setDuracaoEmMinutos(135);
        favorito.setIncluidoNoPlano(true);

        favorito.exibeFichaTecnica();
        favorito.avalia(9);
        favorito.avalia(8);
        favorito.avalia(9);

        System.out.println("Média de avaliações do filme: " +favorito.pegaMedia());

        // Exemplo: lista de títulos com ArrayList (aceita Filme e Serie)
        Filme filmeDoPaulo = new Filme();
        filmeDoPaulo.setNome("O Poderoso Chefão");
        filmeDoPaulo.avalia(10);

        Filme meuFilme = new Filme();
        meuFilme.setNome("Clube da Luta");

        Filme outroFilme = new Filme();
        outroFilme.setNome("Interestelar");

        ArrayList<Titulo> listaDeTitulos = new ArrayList<>();
        listaDeTitulos.add(filmeDoPaulo);
        listaDeTitulos.add(meuFilme);
        listaDeTitulos.add(outroFilme);

        // Exemplo com Serie
        Serie lost = new Serie();
        lost.setNome("Lost");
        lost.setAnoDeLancamento(2000);
        lost.exibeFichaTecnica();
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(10);
        lost.setMinutosPorEpisodio(50);

        listaDeTitulos.add(lost);

        System.out.println("Tamanho da lista " + listaDeTitulos.size());
        System.out.println("Primeiro título " + listaDeTitulos.get(0).getNome());

        for (Titulo item : listaDeTitulos) {
            System.out.println(item.getNome());
            if (item instanceof Filme) {
                Filme filme = (Filme) item;
                System.out.println("Classificação " + filme.getClassificacao());
            }
        }

        System.out.println("Duração para maratonar Lost: " + lost.getDuracaoEmMinutos());
    }

}
