// package medievalrpg.personagens;

import com.medievalrpg.estrategias.IWeaponStrategy;

/**
 * Contexto: A classe que usa uma referência a uma interface de estratégia. 
 * Representa um personagem genérico no jogo.
 */
public abstract class Personagem {
    protected String nome;
    protected int vida;
    protected int mana;
    protected IWeaponStrategy armaEquipada;

    public Personagem(String nome, int vida, int mana) {
        this.nome = nome;
        this.vida = vida;
        this.mana = mana;
    }

    // O método que delega a ação para a Strategy
    public void atacar(Personagem alvo) {
        if (this.armaEquipada != null) {
            this.armaEquipada.atacar(this, alvo);
        } else {
            System.out.println(this.nome + " está desarmado e não pode atacar!");
        }
    }

    // O "setStrategy" do padrão [cite: 38]
    public void equiparArma(IWeaponStrategy novaArma) {
        this.armaEquipada = novaArma;
        System.out.println(this.nome + " equipou uma nova arma.");
    }
    
    public void receberDano(int dano) {
        this.vida -= dano;
        System.out.println(this.nome + " recebeu " + dano + " de dano. Vida restante: " + this.vida);
    }
    
    public boolean estaVivo() {
        return this.vida > 0;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public int getMana() { return mana; }
    public void setMana(int mana) { this.mana = mana; }
}