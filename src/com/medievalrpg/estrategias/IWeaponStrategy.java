// package medievalrpg.estrategias;

import com.medievalrpg.personagens.Personagem;

/**
 * Strategy: A interface comum que define o método de comportamento. 
 * Todas as armas implementarão esta interface para encapsular seu algoritmo de ataque.
 */
public interface IWeaponStrategy {
    void atacar(Personagem atacante, Personagem alvo);
}