package jogo;

public class Jogo {
    public static void main(String[] args) {

        Personagem p1 = new Personagem("Oscar", 100, 30);
        Personagem p2 = new Personagem("Aria", 85, 40);
        
        System.out.println(p1.nome + " entrou no jogo com " + p1.vida + " de vida.");
        System.out.println(p2.nome + " atacou e causou " + p2.atacar() + " de dano!");
    }
}
