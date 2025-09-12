package Animal;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TesteAnimal {
    public static void main(String[] args) {
        LojaDePets minhaLoja = new LojaDePets("Meu Cantinho Feliz");
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\n--- Loja de Pets: " + minhaLoja.getNome() + " ---");
            System.out.println("1. Adicionar novo animal");
            System.out.println("2. Adotar um animal");
            System.out.println("3. Listar animais disponíveis");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.println("\n--- Adicionar Novo Animal ---");
                        System.out.print("Qual tipo de animal? (1) Cachorro, (2) Gato: ");
                        int tipoAnimal = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();
                        System.out.print("Idade: ");
                        int idade = scanner.nextInt();
                        scanner.nextLine();

                        if (tipoAnimal == 1) {
                        	
                            System.out.print("Raça do Cachorro: ");
                            String raca = scanner.nextLine();
                            minhaLoja.adicionarAnimal(new Cachorro(nome, idade, raca));
                            System.out.println( nome + "' adicionado com sucesso!");
                            
                        } else if (tipoAnimal == 2) {
                        	
                            System.out.print("Cor do Gato: ");
                            String cor = scanner.nextLine();
                            minhaLoja.adicionarAnimal(new Gato(nome, idade, cor));
                            System.out.println(nome + "' adicionado com sucesso!");
                            
                        } else {
                        	
                            System.out.println("Tipo de animal inválido.");
                            
                        }
                        break;
                    case 2:
                    	
                        System.out.println("\n--- Adotar Animal ---");
                        System.out.print("Digite o id do animal pra adotar: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        minhaLoja.adotarAnimal(id);
                        System.out.println("Animal" + id + " foi adotado com sucesso!");
                        break;
                        
                    case 3:
                        minhaLoja.listarAnimais();
                        break;
                    case 0:
                        System.out.println("Obrigado por usar");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            }catch (AnimalException e) {          	
                System.err.println(e.getMessage());
            }

        } while (opcao != 0);

        scanner.close();
    }
}