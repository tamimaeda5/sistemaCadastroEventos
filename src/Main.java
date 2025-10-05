
import Objetos.Eventos;
import Objetos.usuario;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public  class Main {
    public static void main(String[] args) {
        System.out.printf("Bem-vindo ao sistema de eventos \n \n");

        inicio();
    }
    public static void inicio(){
        String  opcao = Menu();

        if (opcao.equals("1")) {
            cadastrarEvento();
        }
        else if (opcao.equals("2")) {
            Eventos Eventos = new Eventos();
            ArrayList<Eventos> listadeeventos = Eventos.ler();
            System.out.println("Inscreva-se em um evento:");

            for (Eventos eventos : listadeeventos) {
                System.out.println(eventos.numerador + " - " + eventos.nomedoevento);

            }
            Scanner scanner = new Scanner(System.in);
            String escolhaevento = scanner.nextLine();

            cadastrar();
        }
        else if (opcao.equals("3")) {
           return;
        }
        else {
            errar();
        }

        inicio();
    }

    public static String Menu() {
        System.out.println("Informe o que deseja fazer:\n");

        System.out.println("1 - Cadastro de evento");
        System.out.println("2 - Consulta de eventos");
        System.out.println("3 - Sair");

        Scanner scanner = new Scanner(System.in);

        return scanner.nextLine();

    }
    public static void cadastrar() {
        Scanner scanner = new Scanner(System.in);
        usuario usuario = new usuario();

        System.out.println("Cadastro");
        System.out.printf("Nome:");
        usuario.nome = scanner.nextLine();

        System.out.printf("Email:");
        usuario.email = scanner.nextLine();

        System.out.printf("CPF:");
        usuario.cpf = scanner.nextLine();

        usuario.salvar();

        System.out.println("Bem-vindo " + usuario.nome);
    }
    public static void cadastrarEvento() {
        Scanner scanner = new Scanner(System.in);
        Eventos Eventos = new Eventos();
        System.out.println("Cadastro de eventos");
        System.out.printf("Nome do evento:");
        Eventos.nomedoevento = scanner.nextLine();
        System.out.printf("Data:");
        Eventos.data = scanner.nextLine();
        System.out.printf("Local:");
        Eventos.local = scanner.nextLine();
        System.out.println("Seu evento \"" + Eventos.nomedoevento + "\"  foi criado com sucesso!");

        Eventos.salvar();
     }

    public static void errar(){
        System.out.println("Você selecionou uma opção inválida");
    }

}