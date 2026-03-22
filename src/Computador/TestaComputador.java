package Computador;

public class TestaComputador {
    public static void main(String[] args){

        Computador pc = new Computador(1, "Dell", "Intel", "i7", 3.5);

        System.out.println(pc);

        pc = null;

        System.out.println("\nComputador deletado!");
    }
}