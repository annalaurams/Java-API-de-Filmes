public class Main {
    public static void main(String[] args) {
        System.out.println("\nEsse é o Screen Match");
        System.out.println("Filme: Top Gun Maverick");

        int anoDeLancamento = 2022;
        System.out.println("Ano de lançamento: " + anoDeLancamento);

        boolean incluidoNoPlano = true;
        System.out.println("Incluído no plano: " + incluidoNoPlano);
        double notaDoFilme = 8.1 + 6.3 + 8.0;
        System.out.println("Nota do filme: " + notaDoFilme);

        String sinopse;
        sinopse = """
        Depois de mais de trinta anos de serviço como um dos melhores aviadores da Marinha, 
        Pete 'Maverick' Mitchell continua a desafiar as regras e a
        arriscar tudo para permanecer no topo, como um dos melhores pilotos de caça do mundo. 
        """;
        System.out.println(sinopse);

        if(anoDeLancamento > 2020) {
            System.out.println("Lançamento recente");
        } else {
            System.out.println("Lançamento antigo");
        }
    }
}