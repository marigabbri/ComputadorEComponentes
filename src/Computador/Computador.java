package Computador;

public class Computador {
    private int id;
    private String marca;
    private Processador processador;

    public Computador(int id, String marca, String marcaProc, String modelo, double freq){
        this.id = id;
        this.marca = marca;

        // COMPOSIÇÃO
        this.processador = new Processador(marcaProc, modelo, freq);
    }

    @Override
    public String toString(){
        return "Computador { id: " + id + ", marca: " + marca +
                ", processador: " + processador + " }";
    }
}