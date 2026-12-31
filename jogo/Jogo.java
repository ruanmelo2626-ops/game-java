package jogo;

public class Jogo {
    public static void main(String[] args) {
 
        Personagem p1 = new Personagem("Oscar", 100, 17);
        Personagem p2 = new Personagem("Aria", 85, 10);
        
        System.out.println(p1.nome + " entrou no jogo com " + p1.vida + " de vida.");
        System.out.println(p2.nome + " entrou no jogo com " + p2.vida + " de vida.\n");

        //Enquanto a vida de um dos jogadores foi maior que zero um ataca o outro
        while(p1.vida > 0 && p2.vida > 0) {
            System.out.println("\n");
            p2.atacar(p1);
            p1.vida(p1);
            System.out.println("\n");
            p1.atacar(p2);
            p2.vida(p2);
        }
        System.out.println("\n");
        if (p1.vida <= 0) {
            System.out.println(p1.nome + " foi derrotado!\n" + p2.nome + " ganhou!");
        } else {
            System.out.println(p2.nome + " foi derrotado!\n" + p1.nome + " ganhou!");
        }


    }
}
