package Animal;

public class AnimalDeEstimacao implements Animal{
	 private String nome;
	    private int idade;

	    public AnimalDeEstimacao(String nome, int idade) {
	        this.nome = nome;
	        this.idade = idade;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public int getIdade() {
	        return idade;
	    }

	    public void setIdade(int idade) {
	        this.idade = idade;
	    }

	    @Override
	    public void imprimir() {
	        System.out.println("Nome: " + this.nome + ", Idade: " + this.idade + " anos.");
	    }

	    @Override
	    public String toString() {
	        return "AnimalDeEstimacao{" +
	                "nome='" + nome + '\'' +
	                ", idade=" + idade +
	                '}';
	    }
}
