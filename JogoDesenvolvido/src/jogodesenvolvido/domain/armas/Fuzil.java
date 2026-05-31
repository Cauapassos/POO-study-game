/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogodesenvolvido.domain.armas;

/**
 *
 * @author alunolab10
 */
public class Fuzil extends Arma_IF{
    public static int dano = 130;

    @Override
    public int usarArma(){
        return this.dano;
    }
    
}
