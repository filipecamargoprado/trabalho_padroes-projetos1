// package medievalrpg.personagens;

public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, 90, 80);
    }

    // Habilidade Passiva: "Esquiva"
    @Override
    public void receberDano(int dano) {
        if (Math.random() < 0.25) { // 25% de chance de evitar
            System.out.println(this.nome + " se esquivou do ataque!");
        } else {
            super.receberDano(dano);
        }
    }
}