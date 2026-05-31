/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogodesenvolvido.domain.armas;

public abstract class Arma_IF {
    public int dano;

    public int usarArma() {
        return this.dano;
    }

    public String getNome() {
        return getClass().getSimpleName();
    }
}

