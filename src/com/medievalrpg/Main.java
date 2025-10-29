// package com.medievalrpg;

import com.medievalrpg.battle.Batalha;
import com.medievalrpg.characters.Guerreiro;
import com.medievalrpg.characters.Mago;
import com.medievalrpg.characters.Personagem;
import com.medievalrpg.strategies.CajadoArcanoStrategy;
import com.medievalrpg.strategies.EspadaLongaStrategy;

/**
 * Classe Client: Simula a escolha e o processamento com base na estratégia. [cite: 91]
 */
public class Main {
    public static void main(String[] args) {
        // 1. Criação dos personagens (Contextos)
        Personagem korgath = new Guerreiro("Korgath, o Bárbaro");
        Personagem elara = new Mago("Elara, a Arquimaga");

        // 2. Criação das armas (Estratégias Concretas)
        EspadaLongaStrategy espada = new EspadaLongaStrategy();
        CajadoArcanoStrategy cajado = new CajadoArcanoStrategy();

        // 3. Equipando as armas (Definindo a Strategy inicial)
        korgath.equiparArma(espada);
        elara.equiparArma(cajado);

        // 4. Iniciar a batalha
        Batalha arena = new Batalha();
        arena.iniciarBatalha(korgath, elara);
    }
}