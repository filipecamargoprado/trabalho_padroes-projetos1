// package medievalrpg.personagens;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, 70, 150);
    }
    
    // Habilidade Passiva: "Regeneração de Mana"
    public void regenerarMana() {
        this.mana += 10;
        System.out.println(this.nome + " regenerou 10 de mana.");
    }
}