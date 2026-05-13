public class Personagem {

    private String nome;
    private ClassePersonagem classe;
    private int vida;

    public Personagem(String nome, ClassePersonagem classe, int vida) {
        this.nome = nome;
        this.classe = classe;
        this.vida = vida;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                " | Classe: " + classe +
                " | Vida: " + vida;
    }
}