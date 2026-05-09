package View;
import Controller.ColaboradorController;

import java.util.Scanner;

public class ColaboradorView {

    ColaboradorController controller = new ColaboradorController();
    Scanner sc = new Scanner(System.in);
    private boolean certo;
    public void exibirmenu(){
        do {
            System.out.println("Digite seu nome: ");
            String nome = sc.nextLine();

            System.out.println("Digite seu email: ");
            String email = sc.nextLine();

            try {
                certo = controller.cadastrar(nome, email);
                System.out.println("Cadastrado com sucesso.");
            } catch (IllegalArgumentException e) {
                System.out.println(e);
            }
        }while(!certo);
    }

}
