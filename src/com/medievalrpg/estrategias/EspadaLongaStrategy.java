// package medievalrpg.estrategias;

import com.medievalrpg.characters.Personagem;

public class EspadaLongaStrategy implements IWeaponStrategy {
    private static final int DANO_BASE = 15;
    
    @Override
    public void atacar(Personagem atacante, Personagem alvo) {
        System.out.println(atacante.getNome() + " ataca com a Espada Longa!");
        // Lógica do efeito especial "Corte Profundo" (simplificado para dano direto)
        // Uma implementação completa usaria um sistema de status.
        int danoTotal = DANO_BASE;
        if (Math.random() < 0.3) { // 30% de chance de sangramento
            danoTotal += 5;
            System.out.println("Corte Profundo! O ataque causa sangramento, causando dano adicional.");
        }
        alvo.receberDano(danoTotal);
    }
}