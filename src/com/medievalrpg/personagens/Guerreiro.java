// package medievalrpg.personagens;

public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 120, 50);
    }

    // Habilidade Passiva: "Pele Dura"
    @Override
    public void receberDano(int dano) {
        int danoReduzido = (int) (dano * 0.8); // Reduz dano em 20%
        super.receberDano(danoReduzido);
    }
}