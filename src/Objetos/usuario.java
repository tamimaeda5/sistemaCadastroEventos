package Objetos;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class usuario implements Serializable {

    public String nome;
    public String email;
    public String cpf;

public void salvar()  {
    try {
        ObjectOutputStream arquivo = new ObjectOutputStream(new FileOutputStream("events.data"));
        arquivo.writeObject(this);

        System.out.println("Seu cadastro foi realizado com sucesso!");
    }
    catch (Exception e) {
        System.out.println("Ocorreu um erro!");
    }
    }
public void ler(){
    try {
        ObjectInputStream arquivo = new ObjectInputStream(new FileInputStream("events.data"));
        usuario pessoa = (usuario) arquivo.readObject();

        System.out.println("Objeto lido: " + pessoa.nome);
    }
    catch (Exception e) {
        System.out.println("Ocorreu um erro! " + e.getMessage());
    }
}
}
