package Animal;

import java.util.ArrayList;
import java.util.List;

class LojaDePets {
    private String nomeLoja;
    private List<AnimalDeEstimacao> animais;

    public LojaDePets(String nomeLoja) {
        this.nomeLoja = nomeLoja;
        this.animais = new ArrayList<>();
    }

    public void adicionarAnimal(AnimalDeEstimacao animal) {
        this.animais.add(animal);
        System.out.println("Animal " + animal.getNome() + " adicionado com sucesso.");
    }
    
    public void listarAnimais() {
        if (animais.isEmpty()) {
            System.out.println("Não tem animais para adoção no momento.");
            return;
        }

        System.out.println("\n--- Animais Disponíveis na " + this.nomeLoja + " ---");
        for (int i = 0; i < animais.size(); i++) {
            System.out.print("[" + i + "] ");
            animais.get(i).imprimir();
        }
        System.out.println("------------------------------------------");
    }
    
    public void adotarAnimal(int i) throws AnimalException {
        if (i < 0 || i >= animais.size()) {
            throw new AnimalException("Erro: Animal não encontrado");
        }

        AnimalDeEstimacao animalAdotado = animais.remove(i);
        System.out.println("\nParabéns! Você adotou o animal:");
        animalAdotado.imprimir();
    }

	public String getNome() {
		return this.nomeLoja;
	}


}
