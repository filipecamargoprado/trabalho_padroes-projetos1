// package medievalrpg.estrategias;

import com.medievalrpg.personagens.Personagem;

public class CajadoArcanoStrategy implements IWeaponStrategy {
    private static final int DANO_BASE = 8;
    private static final int CUSTO_MANA = 25;
    
    @Override
    public void atacar(Personagem atacante, Personagem alvo) {
        System.out.println(atacante.getNome() + " conjura uma magia com o Cajado Arcano!");
        if (atacante.getMana() >= CUSTO_MANA) {
            atacante.setMana(atacante.getMana() - CUSTO_MANA);
            int danoMagia = DANO_BASE + 10; // Dano da "Bola de Fogo"
            System.out.println("Bola de Fogo! O alvo sofre queimaduras.");
            alvo.receberDano(danoMagia);
        } else {
            System.out.println("Mana insuficiente! Ataque físico fraco.");
            alvo.receberDano(2); // Dano de um golpe com o cajado
        }
    }
}