package jogo;

public class Jogo {
    public static void main(String[] args) {

        Personagem p1 = new Personagem("Oscar", 100, 30);
        Personagem p2 = new Personagem("Aria", 85, 40);
        
        System.out.println(p1.nome + " entrou no jogo com " + p1.vida + " de vida.");
        p2.atacar(p1);

        System.out.print("\nAgora " + p1.nome + " possui " + p1.vida + " de vida");
    }
}
