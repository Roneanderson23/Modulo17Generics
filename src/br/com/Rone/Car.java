package br.com.Rone;

public abstract class Car<T> {

    private T item;

    public void setItem(T item){
        this.item = item;
    }

    public T getItem(){
        return this.item;
    }

}
