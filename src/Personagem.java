public class Personagem {

    private String nome;
    private ClassePersonagem classe;
    private int vida;

    public Personagem(String nome, ClassePersonagem classe, int vida) {
        this.nome = nome;
        this.classe = classe;
        this.vida = vida;
    }

    public void atacar() {

        switch (classe) {

            case GUERREIRO:
                System.out.println(nome + " atacou com espada!");
                break;

            case MAGO:
                System.out.println(nome + " lançou uma magia!");
                break;

            case ARQUEIRO:
                System.out.println(nome + " disparou uma flecha!");
                break;
        }
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                " | Classe: " + classe +
                " | Vida: " + vida;
    }
}