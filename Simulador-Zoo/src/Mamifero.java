public class Mamifero extends Animal {
    private String tipoPelo;

    public Mamifero(String nome, String especie, int idade, String tipoPelo) {
        super(nome, especie, idade);
        this.tipoPelo = tipoPelo;
    }
}
