// package medievalrpg.estrategias;

import com.medievalrpg.medievalrpg.personagens.Personagem;

public class ArcoElficoStrategy implements IWeaponStrategy {
    private static final int DANO_BASE = 12;
    private static final int CUSTO_MANA = 15;
    
    @Override
    public void atacar(Personagem atacante, Personagem alvo) {
        System.out.println(atacante.getNome() + " dispara com o Arco Élfico!");
        if (atacante.getMana() >= CUSTO_MANA) {
            atacante.setMana(atacante.getMana() - CUSTO_MANA);
            System.out.println("Usando 'Chuva de Flechas'!");
            // Em um jogo real, atingiria múltiplos alvos. Aqui, causa dano extra.
            alvo.receberDano(DANO_BASE + 5);
        } else {
            System.out.println("Mana insuficiente! Ataque básico.");
            alvo.receberDano(DANO_BASE);
        }
    }
}