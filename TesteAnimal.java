package Animal;

public class TesteAnimal {
    public static void main(String[] args) {
        LojaDePets minhaLoja = new LojaDePets("Meu Cantinho Feliz");

        minhaLoja.adicionarAnimal(new Cachorro("Marcos", 3, "Golden"));
        minhaLoja.adicionarAnimal(new Gato("Irene", 1, "Branco"));
        minhaLoja.adicionarAnimal(new Cachorro("Manu", 5, "Pastor"));
        minhaLoja.adicionarAnimal(new Cachorro("Gabriel", 4, "York Shire"));

        minhaLoja.listarAnimais();

        try {
            minhaLoja.adotarAnimal(1);
        } catch (AnimalException e) {
            System.err.println(e.getMessage());
        }

        minhaLoja.listarAnimais();

        try {
            minhaLoja.adotarAnimal(99);
        } catch (AnimalException e) {
            System.err.println(e.getMessage());
        }

        try {
            minhaLoja.adotarAnimal(1);
        } catch (AnimalException e) {
            System.err.println(e.getMessage());
        }
        
        minhaLoja.listarAnimais();
    }
}