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

        Personagem p3 = new Personagem(
                "Legolas",
                ClassePersonagem.ARQUEIRO,
                90
        );

        System.out.println(p1);
        p1.atacar();

        System.out.println();

        System.out.println(p2);
        p2.atacar();

        System.out.println();

        System.out.println(p3);
        p3.atacar();
    }
}