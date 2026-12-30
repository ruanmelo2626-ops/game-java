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

    public int atacar() {
        return this.forca;
    }
}