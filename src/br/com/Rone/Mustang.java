package br.com.Rone;

public class Mustang<T, P> extends Car<T> {

    private T item;
    private P potencia;

    Mustang(T item, P potencia) {
        this.item = item;
        this.potencia = potencia;
    }

    public T getItem() {
        return this.item;
    }

    public P getPotencia() {
        return this.potencia;
    }
}
