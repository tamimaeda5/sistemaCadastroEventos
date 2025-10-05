package Objetos;

import java.io.*;
import java.util.ArrayList;

public class Eventos implements Serializable {
    public String nomedoevento;
    public String data;
    public String local;

    public int numerador;

    public void salvar() {
        try {

            ArrayList<Eventos> eventos = ler();
            this.numerador=eventos.size()+1;
            eventos.add(this);

            ObjectOutputStream arquivo = new ObjectOutputStream(new FileOutputStream("events.data"));
            arquivo.writeObject(eventos);

        } catch (Exception e) {
            System.out.println("Ocorreu um erro!" + e.getMessage());
        }
    }

    public ArrayList<Eventos> ler() {
        try {
            ObjectInputStream arquivo = new ObjectInputStream(new FileInputStream("events.data"));
            ArrayList<Eventos> Eventos = ( ArrayList<Eventos>) arquivo.readObject();

            return Eventos;
        } catch (Exception e) {
            return new ArrayList<Eventos>();
        }

    }
}