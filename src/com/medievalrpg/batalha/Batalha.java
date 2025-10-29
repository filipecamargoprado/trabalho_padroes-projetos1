// package medievalrpg.batalha;

import com.medievalrpg.personagens.Mago;
import com.medievalrpg.personagens.Personagem;

public class Batalha {
    public void iniciarBatalha(Personagem p1, Personagem p2) {
        System.out.println("----- A BATALHA COMEÇA -----");
        System.out.println(p1.getNome() + " vs " + p2.getNome());
        
        int turno = 1;
        while(p1.estaVivo() && p2.estaVivo()) {
            System.out.println("\n--- TURNO " + turno + " ---");
            
            // Turno do Personagem 1
            System.out.println("Turno de " + p1.getNome() + " (Vida: " + p1.getVida() + ", Mana: " + p1.getMana() + ")");
            p1.atacar(p2);
            if (!p2.estaVivo()) break;
            
            // Lógica de regeneração de mana do Mago
            if(p1 instanceof Mago) {
                ((Mago) p1).regenerarMana();
            }
            
            System.out.println("--------------------");

            // Turno do Personagem 2
            System.out.println("Turno de " + p2.getNome() + " (Vida: " + p2.getVida() + ", Mana: " + p2.getMana() + ")");
            p2.atacar(p1);
            if (!p1.estaVivo()) break;
            
            // Lógica de regeneração de mana do Mago
            if(p2 instanceof Mago) {
                ((Mago) p2).regenerarMana();
            }
            
            turno++;
        }
        
        System.out.println("\n----- FIM DA BATALHA -----");
        if (p1.estaVivo()) {
            System.out.println(p1.getNome() + " é o vencedor!");
        } else {
            System.out.println(p2.getNome() + " é o vencedor!");
        }
    }
}