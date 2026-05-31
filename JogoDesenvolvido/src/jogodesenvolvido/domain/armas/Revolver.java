package jogodesenvolvido.domain.armas;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alunolab10
 */
public class Revolver extends Arma_IF {
    public static int dano = 120;

    
@Override
public int usarArma(){
        return this.dano;
}

}
