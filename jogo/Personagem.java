package jogo;

public class Personagem {
    public String nome;
    public int vida;
    private int forca;

    public Personagem(String nome, int vida, int forca) {
        this.nome = nome;
        this.vida = vida;
        this.forca = forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public void atacar(Personagem alvo) {
        alvo.vida -= this.forca;
        System.out.println(this.nome + " atacou " + alvo.nome + " e tirou " + this.forca + " de vida!");    
    }
    public void vida(Personagem alvo){
        System.out.print("\nAgora " + alvo.nome + " possui " + alvo.vida + " de vida");
    }
}