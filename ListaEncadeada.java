public class ListaEncadeada<T> {
    No<T> primeiro;
    int tamanho;

    public boolean vazia() {
        return primeiro == null;
    }

    public void adicionaNoInicio(T valor) {
        No<T> novoNo = new No<>(valor);
        if(vazia()){
            primeiro = novoNo;
        }else{
            No<T> aux = primeiro;
            primeiro = novoNo;
            novoNo.proximo = aux;
        }
        tamanho++;
    }

    public void imprime(){
        No<T> aux = primeiro;
        while (aux != null) {
            System.out.println(aux.valor);
            aux = aux.proximo;
        }
    }

    /*Cria os metodos a seguir e adicionar testes na classe Principal*/
    //adicionar no final
    //remover do inicio
    //remover no final

    public void adicionaNoFinal(T valor) {
        No<T> novoNo = new No<>(valor);
        if(vazia()){
            adicionaNoInicio(valor);
        }else {
            No<T> aux = primeiro;
            while (aux.proximo != null) {
                aux = aux.proximo;
            }
            aux.proximo = novoNo;
            tamanho++;
        }
    }

    public T removerNoInicio() {
        if(vazia()){
            return null;
        }else {
            T valor = primeiro.valor;
            primeiro = primeiro.proximo;
            tamanho--;
            return valor;
        }
    }

    public T removerNoFinal() {
        if(vazia()){
            return null;
        }else{
            No<T> ultimo = primeiro;
            No<T> penultimo = null;
            while (ultimo.proximo != null) {
                penultimo = ultimo;
                ultimo = ultimo.proximo;
            }
            T valor = ultimo.valor;
            if (penultimo == null) {
                primeiro = null;          // lista tinha um único elemento
            } else {
                penultimo.proximo = null;
            }
            tamanho--;
            return valor;
        }
    }

    /*Criar os metodos adicionarPorPosicao e removerPorPosicao*/
    public void adicionarPorPosicao(int posicao, T valor) {
        if(posicao < 0 || posicao > tamanho){
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);
        }
        if(posicao == 0){
            adicionaNoInicio(valor);
        }else if(posicao == tamanho){
            adicionaNoFinal(valor);
        }else {
            No<T> novoNo = new No<>(valor);
        }
    }

    public T removerPorPosicao(int posicao) {
        if(posicao < 0 || posicao >= tamanho){
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);
        }
        if(posicao == 0){
            return removerNoInicio();
        }else if(posicao == tamanho-1){
            return removerNoFinal();
        }else {
            return null;
        }
    }
}
