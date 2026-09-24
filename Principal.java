public class Principal {
    public static void main(String[] args) {
        ListaEncadeada<String> lista = new ListaEncadeada<>();

        lista.adicionaNoInicio("Alex");
        lista.adicionaNoInicio("Maria");
        lista.adicionaNoInicio("Joao");

        //lista.imprime();

        lista.adicionaNoFinal("Pedro");
        lista.adicionaNoFinal("Joana");

        lista.imprime();
        System.out.println("Tamanho: " + lista.tamanho);

        System.out.println("Removeu: "+ lista.removerNoInicio());
        lista.imprime();
        System.out.println("Tamanho: " + lista.tamanho);
        System.out.println("Removeu: "+ lista.removerNoFinal());
        lista.imprime();
        System.out.println("Tamanho: " + lista.tamanho);

    }
}
