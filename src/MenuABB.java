import java.util.Scanner;

public class MenuABB {
    public static void main(String[] args) {
        Scanner le = new Scanner(System.in);
            ABbint abb = new ABbint();
            int opcao;
             do{


                System.out.println("0- sair");
                System.out.println("1 - Inserir valor no ABB");
                System.out.println("2- Apresenta ABB (Em ordem)");
                System.out.println("opcao: ");
                opcao = le.nextInt();
                switch (opcao) {
                    case 0:
                        System.out.println("Fechando a execucao");
                        break;
                    case 1:
                        System.out.println("informe valor a ser inserido");
                        int valor= le.nextInt();
                        abb.root = abb.inserir(abb.root, valor);
                        break;
                    case 2:
                        System.out.println("Apresentando a ABB");
                        abb.show(abb.root);
                        break;
                    default:
                        System.out.println("Opcao inválida");
                }
            }while(opcao!=0);
             le.close();
        }
    }

