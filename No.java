public class No<T> {
    T valor;
    No<T> proximo;

    public No() {}

    public No(T valor) {
        this.valor = valor;
    }

    public No(T valor, No<T> proximo) {
        this.valor = valor;
        this.proximo = proximo;
    }
}
