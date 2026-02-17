package ito.poo;

public class App {

    static Mascota mascota;

    static void run(){

        mascota = new Mascota("Satur", 2, "Perro", "Chihuahua");
        System.out.println(mascota);
        mascota.cumpleAños();
        System.out.println("Despues de cumplir años"+ mascota);
    }

    public static void main (String[] args) {run ();}
}

