public class Main {

    public static void main(String[] args) {

        Personagem p1 = new Personagem(
                "Arthur",
                ClassePersonagem.GUERREIRO,
                100
        );

        Personagem p2 = new Personagem(
                "Merlin",
                ClassePersonagem.MAGO,
                80
        );

        System.out.println(p1);
        System.out.println(p2);
    }
}