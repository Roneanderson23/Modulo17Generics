package br.com.Rone;

public class App {

    public static void main(String[] args){

        Mustang<String, Integer> mustang = new Mustang<>("Mustang",500);

        System.out.println("Tipo de carro: " + mustang.getItem() + " com potencia de: " + mustang.getPotencia()+ " horsePower");
    }
}
