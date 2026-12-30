package Jogo;

public class Personagem {
    public String nome;
    public int vida;
    private int forca;

    
    public int Atacar() {
        return this.forca;
    }

    public static void main(String[] args) {

        Personagem p1 = new Personagem();
        p1.nome = "Oscar";
        p1.vida = 100;
        p1.forca = 30;

        Personagem p2 = new Personagem();
        p2.nome = "José";
        p2.vida = 150;
        p2.forca = 15;

        
        Personagem p3 = new Personagem();
        p3.nome = "Oscar";
        p3.vida = 100;
        p3.forca = 30;

        Personagem p4 = new Personagem();
        p4.nome = "João";
        p4.vida = 120;
        p4.forca = 20;
    }
}
