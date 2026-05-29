public static class Condicional {
    public static void main(String[] args) {
        int anoDeLancamento = 2022;

        if(anoDeLancamento > 2020) {
            System.out.println("Lançamento recente");
        } else {
            System.out.println("Lançamento antigo");
        }

        boolean incluidoNoPlano = true;
        String tipoPlano = "Plus";

        if(incluidoNoPlano == true || tipoPlano.equals("Plus")) {
            System.out.println("Filme disponível");
        } else {
            System.out.println("Filme não disponível");
        }
    }
}